package sakubhai;
import java.util.Scanner;

public class Skl_Practice_14 {
    public static void main(String[] args) {
    //Problem 1
        /*int a=4;
        int b=0;
        try{
            int c=a/b;
            System.out.println(c);
        }
        catch (ArithmeticException e){
            System.out.println("Haha");
        }
        catch (IllegalArgumentException e){
            System.out.println("Hehe");
        }*/

     //Problem 2
     int [] arr={1,2,3};
     Scanner sc=new Scanner(System.in);
     boolean flag=true;
     int i=0;
     while(flag) {
         int id=sc.nextInt();
         try {
             System.out.println(arr[id]);
             flag=false;
         } catch (ArrayIndexOutOfBoundsException e) {
             System.out.println("Invalid index");
             System.out.println(e);
             i++;
         }
         if(i>=4){
             System.out.println("Error");
             break;
         }
     }
    }
}
