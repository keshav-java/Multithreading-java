package Keshav.in.multithreading.practice;

public class Main {
    public static void main(String[] args) throws InterruptedException {
        HelloThread t1 = new HelloThread(1);
        HelloThread t2 =new HelloThread(2);
        t1.start();
        t2.join();
        t2.start();
    }
}
