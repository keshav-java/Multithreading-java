package Keshav.in.multithreading.runnable;

public class PrintTask implements  Runnable{
    @Override
    public void run() {
        String threadName = Thread.currentThread().getName();
        System.out.printf("Executing task with char %c on "+ "Thread: %s \n ",
                targetCharacter,threadName);
        for (int i = 1; i < 20; i++) {
            try {
                Thread.sleep(50);
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
            System.out.printf("%d:%c ",i, targetCharacter);
        }
        System.out.printf(" \n %c  task complete\n",targetCharacter);

    }
    private final char targetCharacter;
    public PrintTask(char targetCharacter){
        this.targetCharacter=targetCharacter;

    }
}
