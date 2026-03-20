package generics.classtypes;

public class Box2 {

    // Generic Constructor
    public <T extends Number> Box2(T val){
        return ;
    }

    public static void main(String[] args) {
        Box2 b=new Box2(2);
        System.out.println(b);
    }
}
