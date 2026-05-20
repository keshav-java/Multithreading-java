package Keshav.in.multithreading;

import Keshav.in.multithreading.threadclass.FirstTask;
import Keshav.in.multithreading.threadclass.SecondTask;
import Keshav.in.multithreading.threadclass.ThirdTask;

public class ExtendedMultiThreading {
    public static void main(String[] args)
    {
        long startTime = System.currentTimeMillis();
        FirstTask t1 =new FirstTask();
        SecondTask t2= new SecondTask();
        ThirdTask t3 = new ThirdTask();
        System.out.println("\n starting first thread");
        t1.start();
        t1.setPriority(3);
        System.out.println("\n starting second thread");
        t2.start();
        t2.setPriority(Thread.MIN_PRIORITY);
        System.out.println("\n starting third thread");
        t3.start();
        t3.setPriority(10 );
        long endTime =System.currentTimeMillis();
        System.out.printf("\n %s  time taken :    %d ",
                Thread.currentThread().getName(),endTime-startTime);

    }

}