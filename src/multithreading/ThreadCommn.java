package multithreading;

class Shareres {
    private int data;
    private boolean hasdata;

    public synchronized void produce(int val) {
        while (hasdata) {
            try {
                wait();
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        }
        data = val;
        hasdata = true;
        System.out.println("Produced: " + val);
        notify();
    }

    public synchronized int consume() { // Removed unnecessary parameter
        while (!hasdata) {
            try {
                wait();
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        }
        hasdata = false;
        System.out.println("Consumed: " + data);
        notify();
        return data;
    }
}

class Producer implements Runnable {
    private Shareres res;

    public Producer(Shareres res) {
        this.res = res;
    }

    @Override
    public void run() {
        for (int i = 0; i < 10; i++) {
            res.produce(i);
        }
    }
}

class Consumer implements Runnable {
    private Shareres res;

    public Consumer(Shareres res) {
        this.res = res;
    }

    @Override
    public void run() {
        for (int i = 0; i < 10; i++) {
            int val = res.consume(); // Removed the unused argument
        }
    }
}

public class ThreadCommn {
    public static void main(String[] args) {
        Shareres sr = new Shareres();
        Thread p = new Thread(new Producer(sr));
        Thread c = new Thread(new Consumer(sr));

        p.start();
        c.start();
    }
}
