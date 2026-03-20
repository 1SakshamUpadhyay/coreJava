package xFinal;

import java.util.function.BiConsumer;

public class Skl_75_ExcepHnd_Lambdas {
    public static void main(String[] args) {
        int[] sn={1,2,3,4};
        int key=3;
        process(sn,key,(s,k)-> {
            try {
                System.out.println(s / k);
            }
            catch (ArithmeticException e){
                e.printStackTrace();
            }
        });
    }

    static void process(int[] sn, int key, BiConsumer<Integer,Integer> consumer) {
        for (int i : sn) {
            consumer.accept(i,key);
        }
    }
}
