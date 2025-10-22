package fanshe;

public class demo1 {
    public static void main(String[] args) throws ClassNotFoundException {
        Class<String> demo1 = String.class;
        System.out.println(demo1);
        Class<?> demo2 = Class.forName("java.lang.String");
        System.out.println(demo2);
        Class<?> demo3 = new String("cpdd").getClass();
        System.out.println(demo3);
    }
}
