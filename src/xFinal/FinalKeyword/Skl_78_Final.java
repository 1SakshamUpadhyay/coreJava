package xFinal.FinalKeyword;

import javax.swing.*;

interface Value {
    int speed = 100; // Final by default in interfaces
    void increment();
}
class Help implements Value {
    static final double pi = 3.14159; // Final variable

    // Cannot use Setpi
//    public double getpi() {
//        return pi;
//    }

    // But we can overload final method
    public final String Airbags(){
        return "4 Airbags";
    }
    public final double Airbags(int pi){
        return Help.pi;
    }
    public void increment() {
        // speed++;
        int Newspeed=Value.speed;
        System.out.println("Speed cannot be changed. Current speed: " + Newspeed);
    }
}
public class Skl_78_Final {
    public static void main(String[] args) {
        Help h=new Help();
        System.out.println(h.Airbags());
        System.out.println("Implementation of final keyword");
    }
}
