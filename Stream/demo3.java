package Stream;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.io.*;

public class demo3 {
    public static void main(String[] args) {
        try(BufferedReader br = new BufferedReader(new FileReader("Stream/employees.txt"))) {
            System.out.print(br.readLine());
            br
                    .lines()
                    .filter(str -> str.charAt(0) > 'a' && str.charAt(0) < 'z')
                    .forEach(System.out::println);


        } catch(IOException e) {
            e.printStackTrace();
        }
    }
}
