package Thread;

public class demo11 {
    public static void main(String[] args) throws InterruptedException {
         Thread demo =  Thread.startVirtualThread(() -> {
            System.out.println("我是虚拟线程");
        });
        demo.join();
    }
}
