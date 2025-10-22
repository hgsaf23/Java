package fanshe;

import java.io.Serializable;
import java.util.Arrays;

public class demo2 {
    public static void main(String[] args) {
        Class<B> demo1 = B.class;
        Class<?>[] demo2 =  demo1.getInterfaces();
        System.out.println(Arrays.toString(demo2));
    }

    class B implements Serializable {}
}
