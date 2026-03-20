package xFinal;

import java.io.FileWriter;
import java.io.IOException;

// Q3
@FunctionalInterface
interface Myint{
    void display();
}
// Q1
class Mydep {
    @Deprecated
    public void meth1(){
        System.out.println("mE");
    }
}
public class Skl_PracticeAdJ_16 {
    //Q2
    @SuppressWarnings("deprecated")
    public static void main(String[] args) {
        Mydep md=new Mydep();
        md.meth1();

    // Q3
        Myint mi=new Myint() {
            @Override
            public void display() {
                System.out.println("Ha.Ha.Ha.");
            }
        };
        mi.display();

        // Q4
        try {
            FileWriter fw = new FileWriter("Skl_Hend.txt"); // This will clear the file before writing
            fw.write("Multiplication Tables from 2 to 9:\n\n");
            fw.close(); // Close after clearing to avoid appending errors

            fw = new FileWriter("Skl_Hend.txt", true); // Open again in append mode
            for (int s = 2; s <= 9; s++) { // Loop from 2 to 9
                fw.write("Table of " + s + ":\n");
                for (int i = 1; i <= 10; i++) {
                    fw.write(s + " x " + i + " = " + (s * i) + "\n");
                }
                fw.write("\n"); // Space between tables
            }
            fw.close();
            System.out.println("Multiplication tables saved to Skl_Hend.txt");
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
