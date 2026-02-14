class MyTask implements Runnable {
    @Override
    public void run() {
        System.out.println("Thread is running...");
    }
}
public class RunnableExample {
    public static void main(String[] args) {
        Thread t = new Thread(new MyTask());
        t.start();
    }
}
