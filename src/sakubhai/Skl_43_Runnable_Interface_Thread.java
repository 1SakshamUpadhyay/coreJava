package sakubhai;

class MyRunnable1 implements Runnable{
    public void run(){
        int i=0;
        while (i<100) {
            System.out.println("Thread 1 is not a Threat");
            i++;
        }
    }
}
class MyRunnable2 implements Runnable{
    public void run(){
        int i=0;
        while (i<100) {
            System.out.println("Thread 2 is not a Threat");
            i++;
        }
    }
}
public class Skl_43_Runnable_Interface_Thread {
    public static void main(String[] args) {
        MyRunnable1 bullet1=new MyRunnable1();
        Thread t1=new Thread(bullet1);

        MyRunnable2 bullet2=new MyRunnable2();
        Thread t2=new Thread(bullet2);

        t1.start();
        t2.start();
    }
}
