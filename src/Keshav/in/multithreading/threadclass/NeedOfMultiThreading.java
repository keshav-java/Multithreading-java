package Keshav.in.multithreading.threadclass;

public class NeedOfMultiThreading {
    public static void main(String[] args)
    {  long startTime = System.currentTimeMillis();
        for (int i = 1; i < 100; i++) {
            System.out.printf("%d ",i);
        }
        System.out.printf("\n task complete");
        for (int i = 1; i < 100; i++)
        {
            System.out.printf("%d$ ",i);}
        System.out.printf("\n task complete");
        for (int i = 1; i < 100; i++)
        {
            System.out.printf("%d* ",i);
        }
        long endTime =System.currentTimeMillis();
        System.out.printf("\n time taken %d ", endTime-startTime);

    }

}