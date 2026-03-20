package sakubhai;

public class Skl_53_FinallyBlock {
    public static int greet(int n){
//        try{
//            int c=6/3;
//            return c;
//        }
//        catch (Exception e){
//            System.out.println(e);
//        }
//        finally {
//            System.out.println("End of a function");
//        }
//        return 0;
        try{
            int i=1;
            while(i<n){
                if(i%3==0){
                    break;
                }
                else {
                    i++;
                    return i;
                }
            }
        }
        catch (Exception e){
            System.out.println(e);
        }
        finally {
            System.out.println("End of a function");
        }
        return 0;
    }
    public static void main(String[] args) {
        int k=greet(5);
        System.out.println(k);
    }
}
