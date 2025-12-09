package threads;

public class MyRunnableThread implements Runnable{
    @Override
    public void run() {
        System.out.println("child runnable thread ...");
    }
}
