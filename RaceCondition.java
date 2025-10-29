package concurrency;

public class RaceCondition {
    public static void main(String [] args) {
        RunnableTask task = new RunnableTask();
        Thread worker1 = new Thread(task);
        Thread worker2 = new Thread(task);

        worker1.start();
        worker2.start();

        try {
            worker1.join();
            worker2.join();
        } catch(Exception exception) {
            System.out.println("Error");
        }

        System.out.println(Counter.getCount());
    }
    
}
