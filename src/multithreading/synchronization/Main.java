package multithreading.synchronization;

class MyThread extends Thread{
    private Counter counter;

    public MyThread(Counter counter){
        this.counter=counter;
    }
    @Override
    public void run() {
        for(int i=0;i<1000;i++){
            counter.increm();
        }
    }
}
public class Main {
    public static void main(String[] args) {
        Counter c=new Counter();
        MyThread t1=new MyThread(c);
        MyThread t2=new MyThread(c);
        t1.start();
        t2.start();
        try{
            t1.join();
            t2.join();
        }
        catch (Exception e){

        }
        // Without synchronized it will be less than or equal to 2000 but not exactly.
        System.out.println(c.getcount());
    }
}
