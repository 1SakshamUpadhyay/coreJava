package sakubhai;

public class Skl_48_TryCatch_Block {
    public static void main(String[] args) {
        int a=200;
        int b=0;
        try{
            System.out.println(a/b);
        }
        catch (Exception e){
            System.out.println("Exception occurs:reason");
            System.out.println(e);
        }
        System.out.println("Finally executed");
    }
}
