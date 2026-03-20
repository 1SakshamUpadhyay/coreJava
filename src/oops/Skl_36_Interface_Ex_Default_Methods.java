package oops;

interface Mycamera{
    void takesnap();
    void recordvideo();

    //Private methods can be used within a class
    private void greet(){
        System.out.println("Namaste");
    }
    //Default Method
    default void recordin4K(){
        greet();
        System.out.println("4K Movies of SRK...");
    }
}
interface Mywifi{
    String[] getnetworks();
    void connecttoNetwork(String network);
}
class MyCellphone{
    void callnumber(int phonenumber){
        System.out.println("Calling:"+phonenumber);
    }
    void pickingcall(){
        System.out.println("Connecting..");
    }
}
class MySmartphone extends MyCellphone implements Mycamera,Mywifi{
    // All are interface methods which is multiple inheritance
    public void mymethod(){
        System.out.println("Smartphone method");
    }
    public void takesnap(){
        System.out.println("Take snap");
    }
    public void recordvideo(){
        System.out.println("Record it");
    }
    public String[] getnetworks(){
        System.out.println("Getting Networks available");
        String[] netlist={"Jio","Airtel","VI"};
        return netlist;
    }
    /*@Override           ----> Here we can override default method
    public void recordin4K(){     ----> But to implement private methods i put this in comments
        System.out.println("Salu Bhai");
    }*/
    @Override
    public void connecttoNetwork(String network) {
        System.out.println("Connecting to:"+network);
    }
}
public class Skl_36_Interface_Ex_Default_Methods {
    public static void main(String[] args) {
        MySmartphone s=new MySmartphone();
        s.mymethod();
        s.recordin4K();
        s.takesnap();
        s.recordvideo();
        String[] ar=s.getnetworks();
        for(String item:ar){
            System.out.println(item);
        }
        s.connecttoNetwork("Jio");
        s.callnumber(90123);
        s.pickingcall();
    }
}
