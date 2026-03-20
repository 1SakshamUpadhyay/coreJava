package sakubhai;
import java.util.Scanner;

public class Skl_50_NestedTryCatch {
    public static void main(String[] args) {
        int [] marks={1,56,8};
        Scanner sc=new Scanner(System.in);
        boolean flag=true;
        while (flag) {
            System.out.println("Enter the array index:");
            int id = sc.nextInt();
            try {
                System.out.println("Hello guys!");
                try {
                    System.out.println(marks[id]);
                    flag=false;
                } catch (ArrayIndexOutOfBoundsException e) {
                    System.out.println("Exception caught in level 2:" + e);
                }
            } catch (Exception e) {
                System.out.println("Exception caught in level 1:" + e);
            }
        }
        System.out.println("Thank you!");
    }
}
