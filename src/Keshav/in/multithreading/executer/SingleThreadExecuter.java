package Keshav.in.multithreading.executer;

import Keshav.in.multithreading.runnable.PrintTask;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;

public class SingleThreadExecuter {
    public static void main(String[] args) throws InterruptedException {
        // single thread executor
     //  ExecutorService service= Executors.newSingleThreadExecutor();
        ExecutorService service = Executors.newFixedThreadPool(2);
        PrintTask task1 = new PrintTask('*');
        PrintTask task2 = new PrintTask('$');
        PrintTask task3 = new PrintTask('%');
        service.submit(task1);
        service.submit(task2);
        service.submit(task3);
        service.shutdown();
        System.out.println("\n *******1");
        {
        if(!service.awaitTermination(10, TimeUnit.SECONDS))
            System.out.println("\n  ******2");
            service.shutdownNow();
    }
    }
}
