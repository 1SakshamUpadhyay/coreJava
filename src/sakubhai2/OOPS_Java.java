package sakubhai2;

class Shape {
    int dim1;
    int dim2;

    public Shape(int dim1, int dim2) {
        this.dim1 = dim1;
        this.dim2 = dim2;
    }

    public int getDim1() {
        return dim1;
    }

    public void setDim1(int dim1) {
        this.dim1 = dim1;
    }

    public int getDim2() {
        return dim2;
    }

    public void setDim2(int dim2) {
        this.dim2 = dim2;
    }
}

class Rectangle extends Shape {
    public Rectangle(int dim1, int dim2) {
        super(dim1, dim2);
    }

    public int area() {
        return this.dim1 * this.dim2;
    }
}

class Square extends Shape {
    public Square(int dim1) {
        super(dim1, -1);
    }

    public int area() {
        return this.dim1 * this.dim1;
    }
}

class Circle extends Shape {
    public Circle(int dim1) {
        super(dim1, -1);
    }

    public double area() {
        return Math.PI * this.dim1 * this.dim1;
    }

    public double circumference() { // Fixed method name
        return 2 * Math.PI * this.dim1;
    }
}

class Cylinder extends Shape {
    public Cylinder(int dim1, int dim2) {
        super(dim1, dim2);
    }

    public double area() {
        return 2 * Math.PI * this.dim1 * (this.dim1 + this.dim2);
    }

    public double volume() {
        return Math.PI * Math.pow(this.dim1, 2) * this.dim2;
    }
}

class Sphere extends Shape {
    public Sphere(int dim1) { // Fixed constructor to take only radius
        super(dim1, -1);
    }

    public double area() {
        return 4 * Math.PI * Math.pow(this.dim1, 2);
    }

    public double volume() {
        return (4 * Math.PI * Math.pow(this.dim1, 3)) / 3;
    }
}

public class OOPS_Java {
    public static void main(String[] args) {
        // Rectangle
        Rectangle r = new Rectangle(4, 3);
        System.out.println("Rectangle Area: " + r.area());

        // Square
        Square s = new Square(5);
        System.out.println("Square Area: " + s.area());

        // Circle
        Circle c = new Circle(7);
        System.out.println("Circle Area: " + c.area());
        System.out.println("Circle Circumference: " + c.circumference());

        // Cylinder
        Cylinder cyl = new Cylinder(5, 10);
        System.out.println("Cylinder Surface Area: " + cyl.area());
        System.out.println("Cylinder Volume: " + cyl.volume());

        // Sphere
        Sphere sp = new Sphere(6);
        System.out.println("Sphere Surface Area: " + sp.area());
        System.out.println("Sphere Volume: " + sp.volume());
    }
}
