package multithreading.executorFramework;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;

public class Executor_Main {
    public static long fac(int n){
        try{
            Thread.sleep(1000);
        }
        catch (Exception e){
            throw new RuntimeException(e);
        }
        long result=1;
        for (int i=1;i<=n;i++)
            result*=i;
        return result;
    }

    public static void main(String[] args) throws InterruptedException {
        long startime=System.currentTimeMillis();
        ExecutorService exe= Executors.newFixedThreadPool(9);
        for (int i=1;i<10;i++){
            int finali=i;
            exe.submit(()->{          // Runnable Interface
                long res=fac(finali);
                System.out.println(res);
            });
        }
        exe.shutdown();
        exe.awaitTermination(100, TimeUnit.SECONDS);
        System.out.println("Total Time:"+(System.currentTimeMillis()-startime));
    }
}
