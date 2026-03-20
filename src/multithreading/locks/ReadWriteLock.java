package multithreading.locks;

import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantReadWriteLock;

public class ReadWriteLock {
    public int count=0;
    
    private final ReentrantReadWriteLock rw=new ReentrantReadWriteLock();
    private final Lock read=rw.readLock();
    private final Lock write=rw.writeLock();

    public void incr(){
        write.lock();
        try{
            count++;
            Thread.sleep(50);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        } finally {
            write.unlock();
        }
    }

    public int getCount(){
        read.lock();
        try{
            return count;
        }
        finally {
            read.unlock();
        }
    }

    public static void main(String[] args) throws InterruptedException {
        ReadWriteLock rwl=new ReadWriteLock();

        Runnable r=new Runnable() {
            @Override
            public void run() {
                for(int i=0;i<10;i++){
                    System.out.println(Thread.currentThread().getName()+" read:"+rwl.getCount());
                }
            }
        };

        Runnable w=new Runnable() {
            @Override
            public void run() {
                rwl.incr();
                System.out.println(Thread.currentThread().getName()+" incremented!");
            }
        };

        Thread write=new Thread(w);
        Thread read1=new Thread(r);
        Thread read2=new Thread(r);

        write.join();
        read1.join();
        read2.join();

        write.start();
        read1.start();
        read2.start();

        System.out.println("Final count:"+rwl.getCount());
    }
}
