package sakubhai;

class MyRun implements Runnable{
    @Override
    public void run() {
        for(int i=1;i<=5;i++) {
            System.out.println("Thread " + Thread.currentThread().getId() + ":" + i);
            try {
                Thread.sleep(500);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
    }
}
public class practice1 {
    public static void main(String[] args) {
        MyRun r1=new MyRun();
        MyRun r2=new MyRun();

        Thread t1=new Thread(r1);
        Thread t2=new Thread(r2);

        t1.start();
        t2.start();
    }
}
