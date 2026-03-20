package sakubhai2;

import java.util.HashSet;

public class Skl_60_HashSet {
    public static void main(String[] args) {
        HashSet<Integer> h1=new HashSet<>(6,0.5f);
        Object h2;
        h1.add(5);
        h1.add(6);
        h1.add(7);
        h1.add(11);
        h1.add(11);
        System.out.println(h1);
        h2=h1.clone();
        System.out.println(h2);
    }
}
