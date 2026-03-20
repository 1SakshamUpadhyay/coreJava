package sakubhai2;
import java.util.Scanner;

class InValidInputException extends Exception {
    public InValidInputException(String name) {
        super(name);
    }
}
class DivisionByZeroException extends Exception {
    public DivisionByZeroException(String name) {
        super(name);
    }
}
class MaxInputException extends Exception {
    public MaxInputException(String name) {
        super(name);
    }
}
public class Skl_65_Custom_Calculator {
    public static void main(String[] args) throws InValidInputException,DivisionByZeroException,MaxInputException{
        System.out.println("Enter your choice:");
        Scanner sc = new Scanner(System.in);
        int choice = sc.nextInt();

        try {
            if (choice >= 1 && choice <= 4) {
                System.out.println("Enter two values:");
                int x = sc.nextInt();
                int y = sc.nextInt();
                if (x >= 1000 || y >= 1000) {
                    throw new MaxInputException("Input too large! Enter values less than 1000.");
                }
                switch (choice) {
                    case 1:
                        System.out.println("Result: " + (x + y));
                        break;
                    case 2:
                        System.out.println("Result: " + (x - y));
                        break;
                    case 3:
                        System.out.println("Result: " + (x * y));
                        break;
                    case 4:
                        if (y == 0) {
                            throw new DivisionByZeroException("Mat kar 0 se divide");
                        }
                        System.out.println("Result: " + (x / y));
                        break;
                }
            } else {
                throw new InValidInputException("Give correct input");
            }
        } catch (InValidInputException | DivisionByZeroException | MaxInputException e) {
            System.out.println(e.getMessage());
        }
    }
}
