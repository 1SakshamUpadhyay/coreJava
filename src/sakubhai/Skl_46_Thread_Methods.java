package sakubhai;

class MyThr2 extends Thread{
    public void run(){
        int i=0;
        while(true) {
            System.out.println("Thank you ji:");
            try{
                Thread.sleep(500);
            }
            catch (InterruptedException e){
                System.out.println(e);
            }
        }
    }
}
class MyThr3 extends Thread{
    public void run(){
        int i=0;
        while(i<10) {
            System.out.println("My Thank you ji:");
            i++;
        }
    }
}
public class Skl_46_Thread_Methods {
    public static void main(String[] args) {
        MyThr2 t1=new MyThr2();
        MyThr3 t2=new MyThr3();
        t1.start();

        // This allows t1 to finished first
        try{
            t1.join();
        }
        catch (Exception e){
            System.out.println(e);
        }

        // Afterward it will take t2 thread
        t2.start();

        if(t1.isAlive()){
            System.out.println("T1 is still running");
        }
        else{
            System.out.println("T1 has finished");
        }
    }
}
