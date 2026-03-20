package multithreading.executorFramework;

import java.util.concurrent.*;

public class Future_Main {
    public static void main(String[] args) throws ExecutionException, InterruptedException {
        ExecutorService es= Executors.newSingleThreadExecutor();
        Callable<String> c=()->"Hello";
        Future<String> f=es.submit(()->"Hello"); // Callable Interface
        System.out.println(c);
        System.out.println(f.get());
        es.shutdown();
    }
}
