package Keshav.in.multithreading.threadclass;

public class FirstTask extends Thread{
    public  void run(){
        for (int i = 1; i < 10; i++) {
            System.out.printf("%d ",i);
        }
        System.out.println(" \n first task complete");
    }
}
