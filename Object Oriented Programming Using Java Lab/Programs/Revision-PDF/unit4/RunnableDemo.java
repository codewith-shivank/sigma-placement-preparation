package unit4;
public class RunnableDemo implements Runnable {
    @Override
    public void run() {
        System.out.println("Working: " + Thread.currentThread().getState());
    }
    public static void main(String[] args) throws InterruptedException {
        Thread worker = new Thread(new RunnableDemo());
        worker.setPriority(8); // A hint to the scheduler, not a promise of order.
        System.out.println("Before start: " + worker.getState());
        System.out.println("Priority: " + worker.getPriority());
        worker.start();
        worker.join(); // Wait for run() to finish before reading the last state.
        System.out.println("After join: " + worker.getState());
    }
}
