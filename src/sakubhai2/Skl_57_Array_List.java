package sakubhai2;
import java.util.*;
import java.util.ArrayList;

public class Skl_57_Array_List {
    public static void main(String[] args) {
        ArrayList<Integer> l1=new ArrayList<>();
        ArrayList<Integer> l2=new ArrayList<>(5);
        Object l3;
        l2.add(10);
        l2.add(11);
        l2.add(12);

        l1.add(1);
        l1.add(2);
        l1.add(3);
        l1.add(4);

        l1.add(0,5);
        l1.add(0,1);

        l1.addAll(l2);
        for (int i=0;i<l1.size();i++){
            System.out.println(l1.get(i));
        }
        System.out.println(l1);

        l1.addAll(0,l2);
        System.out.println(l1);

//        l1.clear();
//        System.out.println(l1);

        System.out.println(l1.contains(7));
        System.out.println(l1.set(1,200));

        System.out.println(l1.indexOf(7));    // we can use lastIndexof() method
        // find the last index whose element is 7

        l1.subList(2,5);
        System.out.println(l1);

//        l1.retainAll(l2);
//        System.out.println(l1);     -> Keeps only l2 value

//        l1.removeAll(l2);          -> This method helps to remove l2 from l1
//        System.out.println(l1);

//        l3=l1.clone();                -> Makes duplicate value of l1
//        System.out.println(l3);

        l1.sort(Comparator.naturalOrder()); // ->Ascending order
        System.out.println(l1);
        l1.sort(Comparator.reverseOrder()); // ->Descending order
        System.out.println(l1);
        
    }
}
