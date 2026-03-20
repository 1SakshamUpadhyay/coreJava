package multithreading.locks;

public class Ma {
    public static void main(String[] args) {
        BankAcc ba=new BankAcc();
        Runnable r=new Runnable() {
            @Override
            public void run() {
                ba.with(50);
            }
        };
        Thread t1=new Thread(r,"Thread 1");
        Thread t2=new Thread(r,"Thread 2");
        t1.start();
        t2.start();
    }
}
