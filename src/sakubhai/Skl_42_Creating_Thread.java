package sakubhai;

class MyThread1 extends Thread{
    public void run(){
        int i=0;
        while (i<100) {
            System.out.println("Thread 1 is running");
            i++;
        }
    }
}
class MyThread2 extends Thread{
    public void run(){
        int i=0;
        while (i<100) {
            System.out.println("Thread 2 is running");
            i++;
        }
    }
}
public class Skl_42_Creating_Thread {
    public static void main(String[] args) {
        MyThread1 t1=new MyThread1();
        MyThread2 t2=new MyThread2();
        t1.start();
        t2.start();
    }
}
