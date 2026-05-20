package Keshav.in.multithreading.synch;

public class UpdaterThread extends Thread{
    private  final  Counter counter;

    public UpdaterThread(Counter counter) {
        this.counter = counter;
    }

    @Override
    public void run() {
        for (int i = 0; i <100 ; i++) {
            counter.increment();
        }
    }
}
