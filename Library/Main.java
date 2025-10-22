package Library;

import java.io.*;
import java.util.LinkedList;
import java.util.List;
import java.util.Scanner;

public class Main {


    private static List<Books> LIST;

    public static void main(String[] args) {
        Scanner shuru = new Scanner(System.in);
        System.out.println("正在启动......");
        load();

        while (true) {
            System.out.println("**********************");
            System.out.println("这是一个图书管理系统");
            System.out.println("如有需求请按照说明操作");
            System.out.println("1 查询书籍信息");
            System.out.println("2 添加书籍信息");
            System.out.println("3 删除书籍信息");
            System.out.println("4 修改书籍信息");
            System.out.println("5 退出图书管理系统");
            System.out.println("**********************");
            System.out.print("输入数字:");
            switch (shuru.nextInt()) {
                case 1:
                    insert(shuru);
                    break;
                case 2:
                    list();
                    break;
                case 3:
                    delete(shuru);
                case 5:
                    System.out.println("正在保存图书数据....");
                    save();
                    System.out.println("感谢你的使用");
                    return ;
            }
        }
    }

    private static void insert(Scanner demo) {
        //划重点，写这个是因为写完数字后的回车会被读取，这算是个问题，这样就能有效避免此等问题
        demo.nextLine();
        System.out.print("请输入书籍名称");
        String title = demo.nextLine();
        System.out.print("请输入作者");
        String author = demo.nextLine();
        System.out.print("请输入价格");
        int price = demo.nextInt();

        Books book = new Books(title, author, price);

        demo.nextLine();
        LIST.add(book);
        System.out.println("书籍信息添加成功"+book);
    }

    private static void list() {
        for (Books book : LIST) {
            System.out.println(book);
        }
    }

    private static void save() {
        try(ObjectOutputStream stream = new ObjectOutputStream(new FileOutputStream("demo1.txt"))){
            stream.writeObject(LIST);
            stream.flush();
        } catch(IOException e) {
            e.printStackTrace();
        }
    }

    private static void load() {
        File file = new File("demo1.txt");
        if (file.exists()) {
            try(ObjectInputStream stream = new ObjectInputStream(new FileInputStream("demo1.txt"))) {
                LIST =  (List<Books>)stream.readObject();
            } catch(IOException e) {
                e.printStackTrace();
            } catch (ClassNotFoundException e) {
                throw new RuntimeException(e);
            }
        } else {
            LIST = new LinkedList<>();
        }
    }

    private static void delete(Scanner shuru){
        shuru.nextLine();
        System.out.print("请输入要删除的书籍ID");
        int index = shuru.nextInt();
        shuru.nextLine();
        while (index > LIST.size() || index < 0) {
            System.out.println("没有对应的书籍，请重新输入");
            index = shuru.nextInt();
            shuru.nextLine();
        }
        LIST.remove(index);
        System.out.println("删除成功"+index);
    }

    private static void setbook(Scanner demo) {
        demo.nextLine();
        System.out.print("请输入你要修改的书籍ID");
        int index = demo.nextInt();
        demo.nextLine();
        while (index > LIST.size() || index < 0) {
            System.out.println("没有对应书籍，请重新输入");
            index = demo.nextInt();
            demo.nextLine();
        }
        Books book = LIST.get(index);
        System.out.println("请输入书籍名字");
        book.settitle(demo.nextLine());
        System.out.println("请输入书籍作者");
        book.setauthor(demo.nextLine());
        System.out.println("请输入书籍价格");
        book.setprice(demo.nextInt());
        demo.nextLine();
        System.out.println("书籍信息修改成功");
    }
}
