package multithreading.synchronization;

public class Counter {
    private int count;

    // public synchronized void increm() -> This is synchronized method
    public void increm(){     // We used synchronized block to independently handling threads
        synchronized (this){
            count++;
        }
    }
    public int getcount(){
        return count;
    }
}
