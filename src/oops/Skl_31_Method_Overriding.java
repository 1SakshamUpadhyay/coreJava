package oops;

class A{
    public void Saku(){
        System.out.println("I am Don");
    }
    public void meth(){
        System.out.println("I am a method in a class A");
    }
}
class B extends A{
    @Override
    public void meth(){
        System.out.println("I am a method in a class B");
    }
    public void meth2(){
        System.out.println("I am a method 2 in a class B");
    }
}
public class Skl_31_Method_Overriding {
    public static void main(String[] args) {
        A a=new A();
        a.meth();
        B b=new B();
        b.meth();
    }
}
