package oops;

abstract class Parent{
    public Parent(){
        System.out.println("I am a Parent");
    }
    public void sayhello(){
        System.out.println("hello");
    }
    int a=5;
    abstract public void greet();
    abstract public void food();
}
class Child extends Parent{
    public void greet(){
        System.out.println("Namaste");
    }
    public void food(){
        System.out.println("Ladoo");
    }
    public void hi(){
        System.out.println("hi");
    }
}
public class Skl_34_AbstractClass_Method {
    public static void main(String[] args) {
        // We cannot create an object of an abstract class
        // Parent p=new Parent();  -> Throw Error

        // We can create instance of abstract class for runtime polymorphism
        System.out.println("YEH HAI BACCHE KA OBJECT KA RESULT JAB INSTANCE PARENT HAI");
        Parent pama=new Child();
        pama.food();
        pama.greet();
        System.out.println();
        System.out.println("YEH HAI BACCHE KA OBJECT KA RESULT JAB INSTANCE BHI BACCHA HAI");
        Child c=new Child();
        c.a=7;
        System.out.println(c.a);
        c.greet();
        c.food();
        c.sayhello();
        c.hi();
    }
}
