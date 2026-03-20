package multithreading.locks;

import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

public class FairLock {
    private final Lock l=new ReentrantLock(true);

    public void accessres(){
        l.lock();
        try{
            System.out.println(Thread.currentThread().getName()+" acquired!");
            Thread.sleep(1000);
        }
        catch (Exception e){
            Thread.currentThread().interrupt();
        }
        finally {
            System.out.println(Thread.currentThread().getName()+ "released!");
            l.unlock();
        }
    }
    public static void main(String[] args) {
        FairLock fl = new FairLock();

        Runnable r = new Runnable() {
            @Override
            public void run() {
                fl.accessres();
            }
        };
        Thread t1 = new Thread(r, "Thread 1");
        Thread t2 = new Thread(r, "Thread 2");
        try {
            t1.start();
            Thread.sleep(50);
            t2.start();
            Thread.sleep(50);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
