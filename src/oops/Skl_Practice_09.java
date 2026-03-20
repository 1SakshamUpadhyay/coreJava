package oops;
class Rectangle{
    private int lenght;
    private int breadth;

    public Rectangle(int lenght,int breadth){
        this.lenght=lenght;
        this.breadth=breadth;
    }
    public Rectangle(){
        lenght=5;
        breadth=10;
    }
    public int getLenght() {
        return lenght;
    }

    public void setLenght(int lenght) {
        this.lenght = lenght;
    }

    public int getBreadth() {
        return breadth;
    }

    public void setBreadth(int breadth) {
        this.breadth = breadth;
    }
}
class Cylinder{
    private int height;
    private int radius;

    public Cylinder(int height,int radius){
        this.height=height;
        this.radius=radius;
    }

    public int getHeight() {
        return height;
    }

    public void setHeight(int height) {
        this.height = height;
    }

    public int getRadius() {
        return radius;
    }

    public void setRadius(int radius) {
        this.radius = radius;
    }
    public double surfaceArea(){
        return 2*Math.PI*radius*radius+2*Math.PI*radius*height;
    }
}
public class Skl_Practice_09 {
    public static void main(String[] args) {
        Cylinder c=new Cylinder(9,12);
        Rectangle r=new Rectangle();
        //c.setHeight(6);
        //c.setRadius(7);
        int h=c.getHeight();
        System.out.println(h);
        System.out.println(c.surfaceArea());
        System.out.println(r.getBreadth());
        System.out.println(r.getLenght());
    }
}
