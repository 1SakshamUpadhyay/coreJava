package generics.methods;

public class imp {
    public static <T> void print(T[] arr){
        for(T a:arr){
            System.out.print(a+" ");
        }
        System.out.println();
    }

    public static <T> void display(T ele){
        System.out.println("Generic wala:"+ele);
    }
    public static void display(Integer ele){
        System.out.println("Integer wala"+ele);
    }

    public static void main(String[] args) {
        Integer[] intarr={1,2,3,4};
        String[] strarr={"hi","bro"};
        print(intarr);
        print(strarr);

        display(10);
        display("oo");
    }
}
