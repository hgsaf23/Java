package Thread;

public class demo5 {
    public static void main(String[] args) throws InterruptedException {
        ThreadLocal demo1 = new InheritableThreadLocal();
        demo1.set("hello");

        new Thread(() -> {
            demo1.set("world");
        });

        Thread.sleep(500);
        System.out.println(demo1.get());
    }
}
