package sakubhai;
import java.util.Scanner;

public class Skl_47_Errors {
    public static void main(String[] args) {
        //Syntax Error
        /*int a=5
        c=0;
        System.out.println(a);
        */

        //Logical Error
        /* Write a program to print all prime no less than 10*/
        System.out.println(2);
        for(int i=1;i<5;i++) {
            System.out.println(2 * i + 1);    // In this 9 will be printed which is not a prime no.
        }
        //Runtime Error
        int k;
        Scanner sc=new Scanner(System.in);
        k=sc.nextInt();
        System.out.println("Integer part:"+1000/k);
    }
}
