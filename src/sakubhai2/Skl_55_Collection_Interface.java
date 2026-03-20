package sakubhai2;

import java.util.ArrayList;
import java.util.Collection;

public class Skl_55_Collection_Interface {
    public static void main(String[] args) {
        Collection<String> fruitC=new ArrayList<>();
        fruitC.add("banana");
        fruitC.add("mango");
        fruitC.add("apple");
        System.out.println(fruitC);

        fruitC.remove("banana");
        System.out.println(fruitC);

        // contains gives us boolean value
        System.out.println(fruitC.contains("apple"));

        fruitC.forEach((element) -> {
            System.out.println(element);
        });

        fruitC.clear();
        System.out.println(fruitC);
    }
}
