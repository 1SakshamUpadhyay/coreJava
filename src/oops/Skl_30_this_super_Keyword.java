package oops;

class Ekclass{
    int a;
    public int getA(){
        return a;
    }
    Ekclass(int e){
        this.a=e;
    }
    public int returnone(){
        return 1;
    }
}
class Doclass{
    Doclass(int c){
        super();
        System.out.println("I am a Constructor!");
    }
}
public class Skl_30_this_super_Keyword {
    public static void main(String[] args) {
        Ekclass e=new Ekclass(8);
        Doclass d=new Doclass(7);
        System.out.println(e.getA());
    }
}
