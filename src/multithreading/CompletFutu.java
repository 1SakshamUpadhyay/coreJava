package multithreading;

import java.util.concurrent.CompletableFuture;

public class CompletFutu {
    public static void main(String[] args) {
        // Return
        CompletableFuture<String> cf=CompletableFuture.supplyAsync(()->{
            return "ok "+Thread.currentThread().getName();
        });
        System.out.println(cf.join());

        CompletableFuture<String> future = CompletableFuture.supplyAsync(() -> "Hello")
                .thenApply(result -> result + " World").thenApply(result -> result + "!");

        System.out.println(future.join());

        CompletableFuture<String> future1 = CompletableFuture.supplyAsync(() -> "Hello");
        CompletableFuture<String> future2 = CompletableFuture.supplyAsync(() -> "Hi");

        CompletableFuture<String> combinedFuture = future1.thenCombine(future2, (res1, res2) -> res1 + " " + res2);

        System.out.println(combinedFuture.join());
    }
}
