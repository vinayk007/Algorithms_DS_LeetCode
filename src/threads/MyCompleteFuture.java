package threads;

import java.util.concurrent.CompletableFuture;

public class MyCompleteFuture {

    public static void main(String[] args) {

        CompletableFuture<String> completableFuture1 = CompletableFuture.supplyAsync(() -> {
            try {
                for(int i=0; i<10; i++) {
                    System.out.println("thread-1 : " + i);
                    Thread.sleep(1000);
                }
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
            return "done";
        });
       CompletableFuture<String> completableFuture2 = CompletableFuture.supplyAsync(() -> {
            try {
                for(int i=0; i<10; i++) {
                    System.out.println("thread-2 : " + i);
                    Thread.sleep(1500);
                }
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
            return "done";
        });

       CompletableFuture.allOf(completableFuture1, completableFuture2).join();
    }
}
