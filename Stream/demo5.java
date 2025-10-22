package Stream;

import java.io.*;

public class demo5 {
    public static void main(String[] args) {
        try(ObjectOutputStream out = new ObjectOutputStream(new FileOutputStream("Stream/demo1.txt"));
            ObjectInputStream in = new ObjectInputStream(new FileInputStream("Stream/demo1.txt"))
        ){
            Student demo1 = new Student();
            demo1.name = "小明";
            demo1.age = 19;
            out.writeObject(demo1);
            System.out.println(in.readObject());
        } catch(IOException e) {
            e.printStackTrace();
        } catch (ClassNotFoundException e) {
            throw new RuntimeException(e);
        }
    }


    static class Student implements Serializable {
        private static final long serialVersionUID = 123456;
        public String name;
        transient public int age;

        public String toString(){
            return "student" + "{name:" + name + ", age:" + age + "}";
        }
    }
}
