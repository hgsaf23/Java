package Thread;

public class Main {
    public static void main(String[] args) {
        Thread demo1 = new Thread(() -> {
            System.out.println("我是一号线程要做的事");
            for (int i = 0; i < 5; i++) {
                System.out.println("一号开始打印"+i);
                Thread.yield();
            }
        });
        demo1.start();

        Thread demo2 = new Thread(() -> {
            System.out.println("我是二号线程该做的事");
            for (int i = 0; i < 5; i++) {
                    System.out.println("二号开始打印"+i);
            }
        });
        demo2.start();
        demo2.setPriority(Thread.MIN_PRIORITY);
        demo1.setPriority(Thread.MAX_PRIORITY);

        Thread demo3 = new Thread(() -> {
            try {
                System.out.println("l");
                Thread.sleep(1000);
                System.out.println("b");
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
        });

        demo3.start();
        System.out.println("我是主线程的内容");
    }
}
