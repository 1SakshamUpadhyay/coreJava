package multithreading.executorFramework;

import java.util.Arrays;
import java.util.List;
import java.util.concurrent.*;

public class Executor_Methods {
    public static void main(String[] args) throws ExecutionException, InterruptedException {
        ExecutorService es= Executors.newFixedThreadPool(2);
        Future<Integer> f=es.submit(()->1+2);
        Integer i=f.get();
        System.out.println("Sum is:"+i);
        es.shutdown();
        System.out.println(es.isShutdown());
        Thread.sleep(10);
        System.out.println(es.isTerminated());

        // invokeAll()  -> It is used to execute the threads and blocks the main function that will exe later
        Callable<Integer> c1=()->{
            System.out.println("Task1");
            return 1;
        };
        Callable<Integer> c2=()->{
            System.out.println("Task2");
            return 2;
        };
        Callable<Integer> c3=()->{
            System.out.println("Task3");
            return 3;
        };
        ExecutorService es2= Executors.newFixedThreadPool(2);

        List<Callable<Integer>> list= Arrays.asList(c1,c2,c3);
        List<Future<Integer>> f2=es2.invokeAll(list);
        for (Future fu:f2){
            System.out.println(fu.get());
        }
        es2.shutdown();
        System.out.println("Hello Thread!");
    }
}
