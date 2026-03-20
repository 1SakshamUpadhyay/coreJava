package sakubhai;

class Mythread extends Thread{
    public Mythread(String name){
        super(name);
        start();
    }
    public void run(){
        for(int i=1;i<=5;i++){
            System.out.println(Thread.currentThread().getName()+":"+i);
        }
        try{
            Thread.sleep(1000);
        }
        catch(InterruptedException e){
            e.printStackTrace();
        }
    }
}
public class practice2 {
    public static void main(String[] args) {
        for(int i=1;i<=5;i++){
            System.out.println("Main thread:"+i);
        }
        try{
            Thread.sleep(500);
        }
        catch (InterruptedException e){
            e.printStackTrace();
        }
        Mythread mythread=new Mythread("Child Thread");
    }
}
