package sakubhai;
import java.util.Scanner;

public class Skl_49_Handling_SpecificEx {
    public static void main(String[] args) {
        int [] marks={1,56,8};
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the array index:");
        int id=sc.nextInt();

        System.out.println("Enter number:");
        int n=sc.nextInt();
        try{
            System.out.println("The value:"+marks[id]);
            System.out.println("Result:"+marks[id]/n);
        }
        catch (ArithmeticException e){
            System.out.println("ArithmeticException occurred:"+e);
        }
        catch (ArrayIndexOutOfBoundsException e){
            System.out.println("Exception occurred:"+e);
        }
        catch (Exception e){
            System.out.println("Jado:"+e);
        }
    }
}
