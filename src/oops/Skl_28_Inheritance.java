package oops;
class Base{
    int x;

    public int getX() {
        return x;
    }

    public void setX(int x) {
        this.x = x;
        System.out.println("I am in base and setting x");
    }
}
class Derived extends Base{
    int y;

    public int getY() {
        return y;
    }

    public void setY(int y) {
        this.y = y;
    }
}
public class Skl_28_Inheritance {
    public static void main(String[] args) {
        //Creating a base class object
        Base b=new Base();
        b.setX(10);
        System.out.println(b.getX());

        //Creaing a object for a derived class
        Derived d=new Derived();
        d.setX(5);
        System.out.println(d.getX());
    }
}
