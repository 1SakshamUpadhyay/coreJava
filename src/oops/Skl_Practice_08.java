package oops;
//Problem 1
/*class Employee{
    int salary;
    String name;

    public int getSalary(){
        return salary;
    }
    public String getName(){
        return name;
    }
    public void setName(String n){
        name=n;
    }
}*/

//Problem 2
/*class Cellphone{
    public void ring(){
        System.out.println("Ringing..");
    }
    public void vibrate(){
        System.out.println("Vibrating..");
    }
    public void callfriend(){
        System.out.println("Call to Krishna");
    }
}*/

//Problem 3
class Shape {
    float area, perimeter, l, b, r;

    // Method to calculate the area of a square
    public int getAreaS() {
        area = l * l;
        return (int) area;
    }

    // Method to calculate the perimeter of a square
    public int getPerimeterS() {
        perimeter = 4 * l;
        return (int) perimeter;
    }

    // Method to calculate the area of a rectangle
    public int getAreaR() {
        area = l * b;
        return (int) area;
    }

    // Method to calculate the perimeter of a rectangle
    public int getPerimeterR() {
        perimeter = 2 * (l + b);
        return (int) perimeter;
    }

    // Method to calculate the area of a circle
    public int getAreaC() {
        area = (float) (3.14 * r * r);
        return (int) area;
    }

    // Method to calculate the perimeter (circumference) of a circle
    public int getPerimeterC() {
        perimeter = (float) (2 * 3.14 * r);
        return (int) perimeter;
    }
}
public class Skl_Practice_08 {
    public static void main(String[] args) {
        //Problem 1
        /*Employee a=new Employee();
        a.salary=50;
        a.setName("Panditji");
        System.out.println(a.getName());
        System.out.println(a.getSalary());
        */

        //Problem 2
        /*Cellphone samsung= new Cellphone();
        samsung.callfriend();
        samsung.ring();
        samsung.vibrate();*/

        //Problem 3
        Shape square = new Shape();
        Shape rectangle = new Shape();
        Shape circle = new Shape();

        // Setting dimensions for square
        square.l = 10;
        System.out.println("Square Area: " + square.getAreaS());
        System.out.println("Square Perimeter: " + square.getPerimeterS());

        // Setting dimensions for rectangle
        rectangle.l = 5;
        rectangle.b = 10;
        System.out.println("Rectangle Area: " + rectangle.getAreaR());
        System.out.println("Rectangle Perimeter: " + rectangle.getPerimeterR());

        // Setting radius for circle
        circle.r = 10;
        System.out.println("Circle Area: " + circle.getAreaC());
        System.out.println("Circle Perimeter: " + circle.getPerimeterC());
    }
}
