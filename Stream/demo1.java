package Stream;

import java.io.BufferedInputStream;
import java.io.FileInputStream;
import java.io.IOException;

public class demo1 {
    public static void main(String[] args) {
        try(BufferedInputStream stream = new BufferedInputStream(new FileInputStream("Stream/employees.txt"))){
            stream.mark(0);
            System.out.print((char) stream.read());
            System.out.print((char) stream.read());
            System.out.print((char) stream.read());
            System.out.print((char) stream.read());
            stream.reset();
            System.out.print((char) stream.read());
            System.out.print((char) stream.read());
            System.out.print((char) stream.read());
            System.out.print((char) stream.read());
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
