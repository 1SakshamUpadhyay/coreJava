package oops;

class Phone{
    public void greet(){
        System.out.println("Good Morning");
    }
    public void Motu(){
        System.out.println("Hello Motu");
    }
}
class Smartphone extends Phone{
    public void swagat(){
        System.out.println("Swagat nahi karoge humara");
    }
    public void Motu(){
        System.out.println("Ladoo");
    }
}
public class Skl_32_Dynamic_Method_Dispatch {
    public static void main(String[] args) {
        Phone ph=new Smartphone();
        ph.greet();
        ph.Motu();

        Smartphone sh=new Smartphone();
        sh.Motu();
        sh.swagat();
    }
}
