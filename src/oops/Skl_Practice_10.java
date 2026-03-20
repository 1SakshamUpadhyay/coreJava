package oops;

class Circle{
    public int radius;
    public Circle(){
        System.out.println("Non Param");
    }
    public Circle(int r){
        System.out.println("I am a Parameterized Constructor");
        this.radius=r;
    }
    public double area(int radius){
        return Math.PI*radius*radius;
    }
}
class Cylinder1 extends Circle{
    public int height;
    public Cylinder1(int r,int h){
        super(r);
        System.out.println("I am a Cylinder1 Parameterized Constructor");
        this.height=h;
    }
    public double volume(int radius,int height){
        return Math.PI*radius*radius*height;
    }
    public double area(int radius,int height){
        return 2*Math.PI*radius*height;
    }
}
//Program 2
class Cuboid extends Cylinder1{
    public int lenght;
    public Cuboid(int h,int r,int l){
        super(r,h);
        System.out.println("I am Cuboid Parameterized Constructor");
        this.lenght=l;
    }
    public double volume(int lenght,int radius,int height){
        return lenght*radius*height;
    }

    public int getLenght() {
        return lenght;
    }

    public void setLenght(int lenght) {
        this.lenght = lenght;
    }
}
public class Skl_Practice_10 {
    public static void main(String[] args) {
        /* Program 1
        //Circle c=new Circle(5);
        Cylinder1 c=new Cylinder1(5,10);
        System.out.println(c.area(5));
        */

        //Program 2
        Cuboid c=new Cuboid(6,6,6);
        c.setLenght(10);
        System.out.println(c.getLenght());
        System.out.println(c.volume(10,6,6));
    }
}
