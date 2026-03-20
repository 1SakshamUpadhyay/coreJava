package generics.methods;

enum Operation{
    Add,Subtract,Multiply,Divide;

    public <T extends Number> double apply(T a,T b){
        switch (this){
            case Add -> {
                return a.doubleValue()+b.doubleValue();
            }
            case Subtract ->{
                return a.doubleValue()-b.doubleValue();
            }
            case Multiply -> {
                return a.doubleValue()*b.doubleValue();
            }
            case Divide -> {
                return a.doubleValue()/b.doubleValue();
            }
            default -> throw new AssertionError("Error in "+this);
        }
    }
}
public class Test {
    public static void main(String[] args) {
        double op=Operation.Add.apply(3,5);
        System.out.println(op);
    }
}
