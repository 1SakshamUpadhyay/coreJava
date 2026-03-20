package multithreading.executorFramework;

import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

public class Scheduled_Executor {
    public static void main(String[] args) {
        ScheduledExecutorService ses= Executors.newScheduledThreadPool(1);
        ses.scheduleAtFixedRate(()->
            System.out.println("Task is delay by 5 sec!"),5, 5,TimeUnit.SECONDS);

        ses.schedule(()->{
            System.out.println("Shutting down...");
            ses.shutdown();
        },20,TimeUnit.SECONDS);
    }
}
