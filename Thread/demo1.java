package Thread;

import java.io.IOException;

public class demo1 {
    public static void main(String[] args) {
        Thread t = new Thread(() -> {
            try {
                while (true) {
                    if (Thread.currentThread().isInterrupted()) {
                        break;
                    }
                }
                System.out.println("程序被中断了");
            } catch (Exception e) {
                e.printStackTrace();
            }
            System.out.println("hello world");
        });
        t.start();
        try {
            Thread.sleep(3000);
            t.interrupt();
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }
}
