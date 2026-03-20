package sakubhai;
class MyThr extends Thread{
    public MyThr(String name){
        super(name);
    }
    public void run(){
        int i=35;
        System.out.println("Thank you ji");
    }
}
class MyRunn implements Runnable{
    public void run(){
        int i=0;
        while (i<10) {
            System.out.println("Thread 2 is not a Threat");
            i++;
        }
    }
}
public class Skl_44_Thread_Constructor {
    public static void main(String[] args) {
        MyThr m=new MyThr("Ha");
        m.start();
        System.out.println("The id of the thread is :"+m.getId());
        System.out.println("The name of the thread is :"+m.getName());

        MyRunn r=new MyRunn();
        Thread t=new Thread(r,"hello");
        t.start();
        System.out.println("The id of the thread is :"+t.getId());
        System.out.println("The name of the thread is :"+t.getName());
    }
}
