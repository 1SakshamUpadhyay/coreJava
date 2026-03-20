package xFinal;

interface Add{
    void add(int a,int b);
}
class Greeter{
    public void greet(Greeting gr){
        gr.perform();
    }
}
public class Skl_72_PassingBeh1_Oops {
    public static void main(String[] args) {
        Greeter g=new Greeter();
        ChaloChale cc=new ChaloChale();
        //g.greet(cc);
        Greeting le=()-> System.out.println("Hello world!");
        le.perform();

        //Lambda as a Interface type
        // 1)
        Demo d=(a)-> System.out.println("Value hai"+a);
        d.didu(0);

        // 2)
        Add a=(int s,int b)-> System.out.println(s+b);
        a.add(5,5);
    }
}
