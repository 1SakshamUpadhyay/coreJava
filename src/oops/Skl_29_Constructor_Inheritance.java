package oops;
class Base1{
    int x;
    Base1(){
        System.out.println("I am a Base Constructor!");
    }
    Base1(int x){
        System.out.println("Base Constructor with Value of x:"+ x);
    }
}
class Derived1 extends Base1{
    int y;
    Derived1(){
        System.out.println("I am a Derived Constructor!");
    }
    Derived1(int x,int y){
        super(x);
        System.out.println("Derived Constructor with Value of y:"+ y);
    }
}
class ChildDerived extends Derived1{
    int z;
    ChildDerived(){
        System.out.println("I am a ChildDerived Constructor!");
    }
    ChildDerived(int x,int y,int z){
        super(x,y);
        System.out.println("ChildDerived Constructor with Value of z:"+ z);
    }
}
public class Skl_29_Constructor_Inheritance {
    public static void main(String[] args) {
        //Base1 b=new Base1();
        //Derived1 d=new Derived1();
        Derived1 d=new Derived1(7,10);
        System.out.println("Ab baccha paida hogaya");
        ChildDerived c=new ChildDerived(7,10,17);
        // For this child object it takes the constructor of parent class
    }
}
