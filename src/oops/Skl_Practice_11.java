package oops;

/*Program 1 and 2
abstract class Pen{
    abstract public void write();
    abstract public void refill();
}
class Fountain extends Pen{
    public void write(){
        System.out.println("Writing with blue pen");
    }
    public void refill(){
        System.out.println("Refill the ink");
    }
    public void changeNib(){
        System.out.println("Number of point tip 0.5mm");
    }
}*/

/*Program 3 and 5
interface BasicAnimal{
    void sleep();
    void eat();
}
class Monkey{
    public void jump(){
        System.out.println("Jaggu bandar mast kalanadar");
    }
    public void bite(){
        System.out.println("AAa.. katte liya");
    }
}
class Human extends Monkey implements BasicAnimal{
    @Override
    public void bite() {
        System.out.println("Kha liya");
    }

    @Override
    public void jump() {
        System.out.println("Insan ek jumper");
    }

    @Override
    public void eat() {
        System.out.println("Khana kaha lo");
    }

    @Override
    public void sleep() {
        System.out.println("SOO jao");
    }
}*/

/*Program 4
abstract class Telephone{
    abstract public void ring();
    abstract public void lift();
    abstract public void disconnect();
}
class Smartphone2 extends Telephone{
    public void ring(){
        System.out.println("Phone is ringing");
    }
    public void lift() {
        System.out.println("Pick up the call");
    }
    public void disconnect() {
        System.out.println("Bye put phone off..");
    }
}*/

//Program 6 and 7
interface Tvremote{
    void channel();
}
interface Smartremote extends Tvremote{
    void hdchannel();
}
class Tv implements Smartremote{
    public void channel(){
        System.out.println("Normal channel:");
    }
    public void hdchannel(){
        System.out.println("HD channel");
    }
}
public class Skl_Practice_11 {
    public static void main(String[] args) {
        //Program 1 and 2
        /*Fountain b=new Fountain();
        b.write();
        b.refill();
        b.changeNib();
        */

        //Program 3
        /*Human h=new Human();
        h.eat();
        h.sleep();

        //Program 4  -->Polymorphism
        //Telephone t=new Smartphone(); --> this will throw an error

        //Program 5   -->Polymorphism in Q3
        BasicAnimal b=new Human();
        b.sleep();
        b.eat();
        Monkey m=new Human();
        m.bite();
        m.jump();
        */

        //Program 6 and 7
        Tvremote t=new Tv();
        t.channel();
    }
}
