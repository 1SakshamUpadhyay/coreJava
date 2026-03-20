package generics.classtypes;

import java.util.ArrayList;
public class MainClass {
    public static void main(String[] args) {
        // Usage of Generics
        ArrayList<String> list=new ArrayList<>();
        list.add("hello");
        list.add("world");
        System.out.println(list.get(0));

        // Without Generics
        /*Box b=new Box();
        b.setValue(1);
        int val= (Integer) b.getValue();
        System.out.println(val);
        */

        // With Generics
        Box<Integer> nb=new Box<>();
        nb.setValue(1);
        int val1= nb.getValue();
        System.out.println(val1);

        Pair<String,Integer> p=new Pair<>("Hi",20);
        System.out.println(p.getKey());
        System.out.println(p.getValue());
    }
}
