package xFinal;

@FunctionalInterface
interface Demo{
    void didu(int a);
    //void titu();
}
//class AnonDemo implements Demo{
//    @Override
//    public void didu() {
//        System.out.println("This is D M");
//    }
//
//    @Override
//    public void titu() {
//        System.out.println("This is T M");
//    }
//}
public class Skl_69_Lambda_Expression {
    public static void main(String[] args) {
//        Demo ad=new AnonDemo();
//        ad.didu();
//        ad.titu();

        //   Anonymous class Example
//        Demo d=new Demo() {
//            @Override
//            public void didu() {
//                System.out.println("This is D M");
//            }
//            public void titu() {
//              System.out.println("This is T M");
//            }
//        };
//        d.didu();

        //  Lambda Expression Example
        Demo d= (a)->{
            System.out.println("method1 from lambda:"+a);
        };
        d.didu(10);
    }
}