package sakubhai;

class MyTh1 extends Thread{
    public void run(){
        while(true){
            System.out.println("Good Morning");
    }
        }
}
class MyTh3 extends Thread{
    public void run() {
        while (true) {
            try{
                Thread.sleep(200);
            }
            catch(InterruptedException e){
                e.printStackTrace();
            }
            System.out.println("Welcome");
        }
    }
}
public class Skl_Practice_13 {
    public static void main(String[] args) {
        MyTh1 t1=new MyTh1();
        MyTh3 t2=new MyTh3();
//        t1.setPriority(6);
//        t1.setPriority(9);
        //If we are not setting a priority for our threads then it will take norm as default for all
        System.out.println("T1 priority:"+t1.getPriority()+"\nT2 Priority:"+t2.getPriority());
        System.out.println(t2.getState());    // New state
//        t1.start();
          t2.start();
        System.out.println(t2.getState());    // Runnable state
        System.out.println(Thread.currentThread().getState());   //Reference of a Thread
    }
}
