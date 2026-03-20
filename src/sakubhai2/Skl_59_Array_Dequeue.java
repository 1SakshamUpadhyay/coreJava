package sakubhai2;
import java.util.ArrayDeque;

public class Skl_59_Array_Dequeue {
    public static void main(String[] args) {
        ArrayDeque<Integer> ad1=new ArrayDeque<>(5);
        ad1.add(6);
        ad1.add(56);
        ad1.add(9);
        ad1.addFirst(5);
        ad1.addLast(100);
        System.out.println(ad1.getFirst());
        System.out.println(ad1.getLast());
        System.out.println(ad1);
    }
}
