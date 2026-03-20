package xFinal;

public class Skl_WrapperClass {
    public static void main(String[] args) {
        Integer i=1;
        int a=i;  // i.intValue(); Unboxing
        System.out.println(a+i);

        boolean isgg=true;
        Boolean istt=false; // Boolean.valueOf(isgg); Boxing
        System.out.println(istt);

        System.out.println(Integer.max(1,11));
        System.out.println(Integer.toBinaryString(10));
        System.out.println(Integer.min(0,5));

        String str="123";
        System.out.println(Integer.valueOf(str));
    }
}
