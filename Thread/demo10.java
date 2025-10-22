package Thread;



public class demo10 {
    public static void main(String[] args) {
        Thread.ofPlatform()
                .name("AAAA")
                .uncaughtExceptionHandler((_, e) -> {
                    System.out.println("出现了异常"+e);
                })
                .start(() -> {
                        if(true) {
                            throw new RuntimeException("我是异常");
                        }
                        System.out.println("Hello World" + Thread.currentThread().getName());
        });
    }
}
