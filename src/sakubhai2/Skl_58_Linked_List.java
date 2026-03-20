package sakubhai2;

import java.util.LinkedList;

public class Skl_58_Linked_List {
    public static void main(String[] args) {
        LinkedList<Integer> l1=new LinkedList<>();
        l1.add(1);
        l1.addFirst(60);
        l1.add(2);
        l1.add(3);
        l1.addLast(55);
        l1.add(4);
        l1.addLast(100);

        for (int i=0;i<l1.size();i++){
            System.out.println(l1.get(i));
        }
        System.out.println(l1);

        l1.push(4);           // FIFO
        System.out.println(l1);
        l1.pop();
        System.out.println(l1);

        System.out.println(l1.removeFirst());
        System.out.println(l1);

        System.out.println(l1.removeLast());
        System.out.println(l1);

        l1.offer(5);
        System.out.println(l1);
        l1.offerFirst(0);
        System.out.println(l1);
        l1.offerLast(90);
        System.out.println(l1);

        System.out.println(l1.peek());      // -> To get the first element
        System.out.println(l1.getFirst());
        System.out.println(l1.getLast());
    }
}
