package xFinal;

@FunctionalInterface
interface fien{
    void thismethod();
}
class Phone{
    public void showtime(){
        System.out.println("Time is on");
    }
}
class NewPhone extends Phone{
    @Override
    public void showtime(){
        System.out.println("My time is on");
    }
    @Deprecated
    public int sum(int a,int b){
        return a+b;
    }
}
public class Skl_68_JavaAnnotation {
    @SuppressWarnings("deprecation")
    public static void main(String[] args) {
        NewPhone np=new NewPhone();
        np.showtime();
        np.sum(9,0); // it will generate warning
    }
}
