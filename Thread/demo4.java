package Thread;

import java.io.ObjectInput;

public class demo4 {
    public static void main(String[] args) throws InterruptedException {
        Object o1 = new Object();
        Object o2 = new Object();
        Thread demo1 = new Thread(() -> {
           synchronized(o1) {
               try {
                   System.out.println("开始等待");
                   o1.wait();
                   System.out.println("等待结束");
               } catch (InterruptedException e) {
                   throw new RuntimeException(e);
               }
           }
        });
        Thread demo2 = new Thread(() -> {
           synchronized(o1) {
               System.out.println("开始唤醒");
               o1.notify();
               for (int i = 0; i < 50; i++){
                   System.out.println(i);
               }
           }
        });
        demo1.start();
        Thread.sleep(1000);
        demo2.start();

    }

}
