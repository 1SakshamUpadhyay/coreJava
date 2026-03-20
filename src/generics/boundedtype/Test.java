package generics.boundedtype;

interface Printable {
    void print();
}

class Mynumber extends Number implements Printable{

    private final int value;

    public Mynumber(int value) {
        this.value = value;
    }

    @Override
    public void print() {
        System.out.println("Value is:"+value);
    }

    @Override
    public int intValue() {
        return value;
    }

    @Override
    public long longValue() {
        return value;
    }

    @Override
    public float floatValue() {
        return value;
    }

    @Override
    public double doubleValue() {
        return value;
    }
}

class Box<T extends Mynumber & Printable>{
    private T item;

    public Box(T item) {
        this.item = item;
    }

    public void display(){
        item.print();
    }

    public T getItem(){
        return item;
    }
}

public class Test{
    public static void main(String[] args) {
        Mynumber mn=new Mynumber(10);
        Box<Mynumber> b=new Box<>(mn);
        b.display();
    }
}
