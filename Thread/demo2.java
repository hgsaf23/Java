package Thread;

public class demo2 {
    public static void main(String[] args) {
        Thread demo1 = new Thread(() -> {
            System.out.println("线程一开始执行");
            for (int i = 0; i < 20; i++) {
                System.out.println("一打印" + i);
            }
            System.out.println("线程1结束");
        });

        Thread demo2 = new Thread(() -> {
            System.out.println("线程2开始执行");
            for (int i = 0; i < 20; i++) {
                System.out.println("二打印" + i);
                if (i == 10) {
                    try {
                        System.out.println("线程1加入此线程");
                        demo1.join();
                    } catch (InterruptedException e) {
                        throw new RuntimeException(e);
                    }
                }
            }
        });

        demo1.start();
        demo2.start();
    }
}
