package Keshav.in.multithreading.threadclass;

public class SecondTask extends Thread{
    public  void run(){
        for (int i = 1; i < 10; i++) {
            System.out.printf("%d*",i);
        }
        System.out.println("\n second task complete");
    }
}
