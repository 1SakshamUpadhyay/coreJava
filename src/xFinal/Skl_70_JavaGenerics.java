package xFinal;

import java.util.ArrayList;

// Generic class
class Mygeneric<T1,T2>{
    int val;
    private T1 t1;
    private T2 t2;

    public Mygeneric(int val, T1 t1,T2 t2) {
        this.val = val;
        this.t1 = t1;
        this.t2 =t2;
    }

    public int getVal() {
        return val;
    }

    public void setVal(int val) {
        this.val = val;
    }

    public T1 getT1() {
        return t1;
    }

    public void setT1(T1 t1) {
        this.t1 = t1;
    }

    public T2 getT2() {
        return t2;
    }

    public void setT2(T2 t2) {
        this.t2 = t2;
    }
}
public class Skl_70_JavaGenerics {
    public static void main(String[] args) {
        ArrayList<Integer> al=new ArrayList<>();
        //al.add("s1");
        al.add(90);
        al.add(8);
        int a=al.get(1);
        System.out.println(a);

        Mygeneric<String,Integer> mg=new Mygeneric<>(5,"St",10);
        mg.setVal(0);
        Integer t2=mg.getT2();
        System.out.println(mg.getT1());
        System.out.println(mg.getVal());
        System.out.println(t2);
        System.out.println();
    }
}
