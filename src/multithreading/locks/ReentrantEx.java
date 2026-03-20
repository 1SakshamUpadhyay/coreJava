package multithreading.locks;

import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

public class ReentrantEx {
    private final Lock l=new ReentrantLock();
    public void outerclass(){
        l.lock();
        try{
            System.out.println("Outer Method");
            innerclass();
        }
        finally {
            l.unlock();
        }
    }
    public void innerclass(){
        l.lock();
        try{
            System.out.println("Inner Method");
        }
        finally {
            l.unlock();
        }
    }
    public static void main(String[] args) {
        ReentrantEx r=new ReentrantEx();
        r.outerclass();
    }
}
