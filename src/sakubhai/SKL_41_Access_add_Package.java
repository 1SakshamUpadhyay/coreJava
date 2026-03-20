package sakubhai;
import sakubhai2.Demo_40;

class Using extends Demo_40{
    // SUBCLASS
    public void meth2(){
        System.out.println(x);
        System.out.println(y);
        //System.out.println(z);
        //System.out.println(a);
    }
}
public class SKL_41_Access_add_Package {
    public static void main(String[] args) {
        //World
        Demo_40 c=new Demo_40();
        c.meth1();                    // Can only access public method
        System.out.println(c.x);
        //System.out.println(c.y);
        //System.out.println(c.z);

        //SUBCLASS
        Using u=new Using();
        u.meth2();
    }
}
