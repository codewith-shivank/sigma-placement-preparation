package unit4;
public class MultithreadingDemo extends Thread {
    MultithreadingDemo(String name) {
        super(name);
    }
    @Override
    public void run() {
        System.out.println(getName());
    }
    public static void main(String[] args) {
        new MultithreadingDemo("Thread 1").start();
        new MultithreadingDemo("Thread 2").start();
    }
}
