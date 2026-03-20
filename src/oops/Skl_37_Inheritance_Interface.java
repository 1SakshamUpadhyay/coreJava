package oops;

interface Papaji{
    void meth1();
    void meth2();
}
interface Betaji extends Papaji{
    void meth3();
    void meth4();
}
class Mataji implements Betaji{
    @Override
    public void meth1() {
        System.out.println("Meth1");
    }
    @Override
    public void meth2() {
        System.out.println("Meth2");
    }
    @Override
    public void meth3() {
        System.out.println("Meth3");
    }
    @Override
    public void meth4() {
        System.out.println("Meth4");
    }
}
public class Skl_37_Inheritance_Interface {
    public static void main(String[] args) {
        Mataji m=new Mataji();
        m.meth1();
        m.meth2();
        m.meth3();
        m.meth4();
    }
}
