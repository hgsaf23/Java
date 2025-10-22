package fanshe;

import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;

public class Main {
    public static void main(String[] args) throws NoSuchMethodException, InvocationTargetException, InstantiationException, IllegalAccessException {
        Class<Student> demo1 = Student.class;
        Constructor<Student> demo2 = demo1.getDeclaredConstructor(String.class);
        demo2.setAccessible(true);
        Student demo3 = demo2.newInstance("小明");
        demo3.text();
    }
}
