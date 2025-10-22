package Thread;

import java.util.Timer;
import java.util.TimerTask;

public class demo6 {
    public static void main(String[] args) throws InterruptedException {
        Timer timer = new Timer();
        timer.schedule(new TimerTask() {
            public void run() {
                System.out.println("我是延迟任务");
            }
        }, 1000, 1000);
        Thread.sleep(3000);
        timer.cancel();
    }
}
