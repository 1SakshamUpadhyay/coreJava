package multithreading;

class ShareObjn{
    private volatile boolean flag=false;

    public void setflagtrue(){
        flag=true;
    }

    public void printiftrue(){
        while(!flag){

        }
        System.out.println("Flag is true!");
    }
}
public class Test {
    public static void main(String[] args) {
        ShareObjn so=new ShareObjn();

        Thread wth=new Thread(()->{
            try {
                Thread.sleep(1000);
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
            so.setflagtrue();
        });

        Thread rth=new Thread(()->so.printiftrue());
        wth.start();
        rth.start();
    }
}
