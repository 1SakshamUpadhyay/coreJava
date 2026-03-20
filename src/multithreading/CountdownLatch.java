package multithreading;

import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.*;

class DependService implements Callable<String>{
    private final CountDownLatch cl;

    public DependService(CountDownLatch cl){
        this.cl=cl;
    }
    @Override
    public String call() throws Exception {
        try {
            Thread.sleep(2000);
            System.out.println(Thread.currentThread().getName() + " service started...");
        }
        finally {
            cl.countDown();
        }
        return "OK";
    }
}
public class CountdownLatch {
    public static void main(String[] args) throws InterruptedException {
        int nos=3;
        ExecutorService es= Executors.newFixedThreadPool(nos);
        CountDownLatch cl=new CountDownLatch(nos);
        es.submit(new DependService(cl));
        es.submit(new DependService(cl));
        es.submit(new DependService(cl));
        cl.await(1,TimeUnit.SECONDS);

        System.out.println("Main");
        es.shutdown();
    }
}
