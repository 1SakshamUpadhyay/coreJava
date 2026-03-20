package oops;

// Using 2 interfaces in a class
interface Bicycle{
    final int a=45;
    void applybrake(int decrement);
    void speedup(int increment);
}
interface Horncycle{
    void hornK3G();
    void hornMonologue();
}
class AvonCycle implements Bicycle,Horncycle{
    public void blowhorn(){
        System.out.println("Pee Pow");
    }
    public void applybrake(int decrement){
        System.out.println("stop");
    }
    public void speedup(int increment){
        System.out.println("run");
    }
    public void hornK3G(){
        System.out.println("Kabhi Khushi Kabhi Gham");
    }
    public void hornMonologue(){
        System.out.println("Chandu ki chachi na chandu ka chacha ko chandni raat mai chandni chowk " +
                "mai chandi ki chamach se chatni chatai");
    }
}
public class Skl_35_Interface {
    public static void main(String[] args) {
        AvonCycle c=new AvonCycle();
        System.out.println(c.a);
        // c.a=5;  -> cannot modify the properties as they are final
        // Methods of Bicycle class
        c.applybrake(1);
        c.speedup(2);
        c.blowhorn();

        //Methods of Horncycle class
        c.hornK3G();
        c.hornMonologue();
    }
}
