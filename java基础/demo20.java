
//IO写入写出


import java.io.*;

public class demo20 {
    public static void main(String[] args) {
        String filename = "mydiary.txt";

        try (FileWriter writer = new FileWriter(filename)) {
            writer.write("2023-10-27 天气晴\n");
            writer.write("今天学习了Java的文件字符流。\n");
            writer.write("感觉很有用，可以创建和读取文件了！\n");
        } catch (IOException e) {
            e.printStackTrace();
        }

        try (FileReader reader = new FileReader(filename)) {
            int c;
            while ((c = reader.read()) != -1) {
                System.out.print((char)c);
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
