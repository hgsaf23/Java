package Thread;

public class demo7 {
    public static void main(String[] args) throws InterruptedException {
        Thread demo1 = new Thread(() -> {
            while (true) {
                try {
                    System.out.println("程序正在守护中");
                    Thread.sleep(1000);
                } catch (InterruptedException e) {
                    throw new RuntimeException(e);
                }
            }
        });
        demo1.setDaemon(true);
        demo1.start();
        for (int i = 0; i < 10; i++) {
            Thread.sleep(500);
        }
    }
}
