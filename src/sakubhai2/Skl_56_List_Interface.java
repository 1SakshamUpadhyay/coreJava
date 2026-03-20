package sakubhai2;
import java.util.ArrayList;
import java.util.List;

public class Skl_56_List_Interface {
    public static void main(String[] args) {
        List<String> l=new ArrayList<>();
        //List allows us to have duplicate element
        l.add("a1");
        l.add("a1");
        l.add("a2");
        l.add("a2");
        System.out.println(l);

        //List allows us to have null element
        l.add(null);
        l.add(null);
        System.out.println(l);

        //Insertion order
        l.add("a1");
        l.add("a4");
        l.add("a7");
        System.out.println(l);

        //Access element from list
        System.out.println(l.get(5));
    }
}
