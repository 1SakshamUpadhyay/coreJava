package sakubhai;
import java.util.Scanner;

class MyException extends Exception{
    public String toString(){
        return "I am toString()";
    }
    public String getMessage(){
        return "I am getmessage()";
    }
}
class MaxAgeException extends Exception{
    public String toString(){
        return "Age cannot be greater than 125";
    }
    public String getMessage(){
        return "Age cannot be negative";
    }
}
public class Skl_51_Exception_Class {
    public static void main(String[] args) {
        int a;
        Scanner sc=new Scanner(System.in);
        a=sc.nextInt();
        if(a<9) {
            try {
                throw new MyException();
            } catch (Exception e) {
                System.out.println(e.getMessage());
                e.printStackTrace();
            }
            System.out.println("Yes finished!");
        }
    }
}//        try{
//            int c=6/3;
//            return c;
//        }
//        catch (Exception e){
//            System.out.println(e);
//        }
//        finally {
//            System.out.println("End of a function");
//        }
//        return 0;
