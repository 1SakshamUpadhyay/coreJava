package generics.exception;

class MyException extends Exception{
    public <T> MyException(T value){
        super("Exception related to problem:"+value.toString()+" of type "+value.getClass().getName());
    }
}
public class Main {
    public static void main(String[] args) {
        try{
            throw new MyException(123);
        }
        catch (MyException e){
            System.out.println("Exception hai:"+e.getMessage());
        }
        try{
            throw new MyException("String");
        }
        catch (MyException e){
            System.out.println("Exception hai:"+e.getMessage());
        }
    }
}
