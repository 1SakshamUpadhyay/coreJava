package sakubhai;
import java.util.*;
import sakubhai2.S3.S4.*;
// Q1
/*
class Cals{
    public void calculate(int a,int b){
        System.out.println("Result:"+a+b);
    }
}
class ScCals{
    public void calculate(int a,int b){
        System.out.println("Result:"+Math.sin(a+b));
    }
}
class HyCals{
    public void calculate(int a,int b){
        System.out.println("Result:"+a+b);
        System.out.println("Result:"+Math.sin(a+b));
    }
}
*/
//Q3 SUBCLASS
class C2 extends Practice_12_Pro3{
    public void meth3(){
        System.out.println(proi);
        //System.out.println(defi);
    }
}
public class Skl_Practice_12 {
    public static void main(String[] args) {
        System.out.println("Main class");
        //Q2
        System.out.println("Question 2:Input do answer lo");
        Scanner sc=new Scanner(System.in);
        System.out.println(sc.next());
        //Q3
        System.out.println("Ayeye apka intezar tha");
        C2 c=new C2();
        c.meth3();
    }
}
