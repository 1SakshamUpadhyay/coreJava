package xFinal;

class Test extends Thread{
    private StringBuffer sbu;
    public Test(StringBuffer sb){
        this.sbu=sb;
    }
    public void run(){
        for (int i=0;i<1000;i++){
            sbu.append("a");
        }
    }
}
public class StringConstructor {
    public static void main(String[] args) throws InterruptedException {
        // Strings are immutable
        String str1="Hello";
        str1.concat("world");
        System.out.println(str1);

        //These are mutable but are not safe in thread
        StringBuilder sb=new StringBuilder("Hello");
        sb.append("world").append("!");  // ->Method chaining is there
        sb.insert(1,"java");
        sb.replace(1,3,"world");
        sb.delete(1,4);
        sb.reverse();
        System.out.println(sb.charAt(5));
        System.out.println(sb.length());
        String s=sb.toString();
        System.out.println(s);

        // They will ensure the thread safety and other things will be same
        StringBuffer sbu=new StringBuffer();
        Test t1=new Test(sbu);
        Test t2=new Test(sbu);

        t1.start();
        t2.start();

        t1.join();
        t2.join();

        System.out.println(sbu.length());
    }
}
