package Stream;


import java.io.BufferedOutputStream;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.*;


public class demo2 {
    public static void main(String[] args) {
        try(BufferedOutputStream outputStream = new BufferedOutputStream(new FileOutputStream ("Stream/employees.txt"))) {
            outputStream.write("hello donk".getBytes());
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
