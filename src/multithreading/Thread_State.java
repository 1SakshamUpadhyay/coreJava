package multithreading;

public class Thread_State extends Thread {
    @Override
    public void run() {
        System.out.println("RUNNING");
        try {
            Thread.sleep(1000);
            System.out.println("Khatam");
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
    }

    public static void main(String[] args) throws InterruptedException {
        Thread_State t=new Thread_State();
        System.out.println(t.getState());

        t.start();
        System.out.println(t.getState());

        Thread.sleep(200);

        System.out.println(t.getState());

        t.join();
        System.out.println(t.getState());
    }
}
