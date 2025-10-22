package Thread;

import java.util.Date;
import java.util.LinkedList;
import java.util.Queue;

//生产者和消费者
public class demo9 {
    private static Queue<Object> queue = new LinkedList<>();

    public static void main(String[] args) {
        new Thread(demo9::add, "第一个").start();
        new Thread(demo9::add, "第二个").start();

        new Thread(demo9::take, "第一个").start();
        new Thread(demo9::take, "第二个").start();
        new Thread(demo9::take, "第三个").start();

    }

    private static void add(){
        while(true) {
            try{
                Thread.sleep(3000);
                synchronized(queue){
                    String name = Thread.currentThread().getName();
                    System.out.println(name + "厨师出餐了" + new Date());
                    queue.offer(new Object());
                    queue.notifyAll();
                }
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
        }
    }

    private static void take(){
        while(true) {
            try {
                synchronized (queue) {
                    while (queue.isEmpty()) queue.wait();
                    queue.poll();
                    String name = Thread.currentThread().getName();
                    System.out.println(name + "客人拿到了食物,正在享用" + new Date());

                    Thread.sleep(4000);
                }
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
        }
    }
}
