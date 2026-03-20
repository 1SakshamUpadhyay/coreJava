package multithreading.locks;

import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

public class BankAcc {
    private final Lock l=new ReentrantLock();

    private int bal=100;

    public void with(int amt){
        System.out.println(Thread.currentThread().getName()+" is attempting to withdraw "+amt);
        try {
            if (l.tryLock(1000, TimeUnit.MILLISECONDS)) {
                if (bal >= amt) {
                    try {
                        System.out.println(Thread.currentThread().getName() + " is processing");
                        Thread.sleep(3000);
                        bal -= amt;
                        System.out.println(Thread.currentThread().getName() + " Withdraw is completed!");
                    } catch (Exception e) {
                        Thread.currentThread().interrupt();
                    } finally {
                        l.unlock();
                    }
                } else {
                    System.out.println("Nahi hua!");
                }
            } else {
                System.out.println(Thread.currentThread().getName() + " could not aquire the lock");
            }
        }
        catch(Exception e){
            Thread.currentThread().interrupt();
        }
    }
}
