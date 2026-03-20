package sakubhai;

class MyThr1 extends Thread{
    public MyThr1(String name){
        super(name);
    }
    public void run(){
        int i=35;
        while(true) {
            System.out.println("Thank you ji:" + this.getName());
        }
    }
}
public class Skl_45_Thread_Priorities {
    public static void main(String[] args) {
        MyThr1 t1=new MyThr1("Bro");
        MyThr1 t2=new MyThr1("Buddy");
        MyThr1 t3=new MyThr1("Bhai");
        MyThr1 t4=new MyThr1("Anna");
        MyThr1 t5=new MyThr1("Dost (Most Important)");
        t5.setPriority(Thread.MAX_PRIORITY);
        t4.setPriority(Thread.MIN_PRIORITY);
        t3.setPriority(Thread.NORM_PRIORITY);
        t1.start();
        t2.start();
        t3.start();
        t4.start();
        t5.start();
    }
}
