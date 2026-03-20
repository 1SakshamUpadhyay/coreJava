package oops;

interface Mycamera1{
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
interface Mywifi1{
    String[] getnetworks();
    void connecttoNetwork(String network);
}
class MyCellphone1{
    void callnumber(int phonenumber){
        System.out.println("Calling:"+phonenumber);
    }
    void pickingcall(){
        System.out.println("Connecting..");
    }
}
class MySmartphone1 extends MyCellphone1 implements Mycamera1, Mywifi1{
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
public class Skl_38_Polymorphism_Interface {
    public static void main(String[] args) {
        Mycamera1 c= new MySmartphone1();  //This is a smartphone use as it as Camera
        //c.callnumber();  --> This is throw error
        //c.getnetworks();  -->This is an error
        c.recordin4K();
    }
}
