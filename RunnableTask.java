package concurrency;

public class RunnableTask implements Runnable {

    public void run() {
        for(int i =0; i<1000; i++) {
            Counter.increment();
        }

    }
    
}
