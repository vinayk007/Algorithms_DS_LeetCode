package threads;

import java.util.concurrent.CompletableFuture;

public class TestThreads {
    public static void main(String... args){
        System.out.println("main thread 1");

        Thread t1 = new Thread("test thread 1");
        t1.start();
        Thread t2 = new Thread(new MyRunnableThread());
        t2.start();
        CompletableFuture<String> completableFuture = CompletableFuture.supplyAsync(() ->{
                return "from async 1";
        });
        CompletableFuture<String> completableFuture2 = CompletableFuture.supplyAsync(() ->{
                return "from async 2";
        });

        try {
            t2.join();
//           synchronized(){
//               t2.wait();
//           }
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
        System.out.println("main thread 2");
    }
}
