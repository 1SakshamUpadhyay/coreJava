package sakubhai;

class NegativeException extends Exception{
    public String toString(){
        return "Radius cannot be negative";
    }
    public String getMessage(){
        return "Radius cannot be negative";
    }
}
public class Skl_52_Throw_Throws {
    public static double area(int r) throws NegativeException{
        if(r<0){
            throw new NegativeException();
        }
        return Math.PI*r*r;
    }
    public static int divide(int a,int b) throws ArithmeticException{
        return a/b;
    }
    public static void main(String[] args) {
        try {
//            int c = divide(3, 0);
//            System.out.println(c);
            double d=area(-6);
            System.out.println(d);
        }
        catch (Exception e){
            System.out.println("Exception:"+e);
        }
    }
}
