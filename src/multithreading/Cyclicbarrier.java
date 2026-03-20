package multithreading;

import java.util.concurrent.*;

class DependsService implements Callable<String> {
    private final CyclicBarrier cb;

    public DependsService(CyclicBarrier cb){
        this.cb=cb;
    }
    @Override
    public String call() throws Exception {
        System.out.println(Thread.currentThread().getName() + " service started...");
        Thread.sleep(2000);
        System.out.println(Thread.currentThread().getName() + " is waiting...");
        cb.await();
        return "OK";
    }
}
public class Cyclicbarrier {
    public static void main(String[] args) {
        int nos=3;
        ExecutorService es= Executors.newFixedThreadPool(nos);
        CyclicBarrier cb=new CyclicBarrier(nos);
        es.submit(new DependsService(cb));
        es.submit(new DependsService(cb));
        es.submit(new DependsService(cb));

        System.out.println("Main");
        es.shutdown();
    }
}
