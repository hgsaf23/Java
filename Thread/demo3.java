package Thread;

public class demo3 {
    public static int value = 0;
    public static void main(String[] args) throws InterruptedException {
        Thread demo1 = new Thread(() -> {
            for (int i = 0; i < 1000; i++) {
                synchronized(demo3.class) {
                    value++;
                }
            }
        });

        Thread demo2 = new Thread(() -> {
            for (int i = 0; i < 1000; i++) {
                synchronized(demo3.class) {
                    value++;
                }
            }
        });

        demo1.start();
        demo2.start();
        Thread.sleep(1000);
        System.out.println("value: " + value);
    }
}
