package Stream;

import java.io.*;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class demo4 {
    public static void main(String[] args) {
        try(ObjectOutputStream stream = new ObjectOutputStream(new FileOutputStream("Stream/employees.txt"))) {
            List<String> list = new ArrayList<>(Arrays.asList("a", "b"));
            stream.writeObject(list);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
