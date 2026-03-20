package xFinal.StaticKeyword;

public class Skl_77_Test_Of_Static {
    public static void main(String[] args) {
        Student s1=new Student();
        Student s2=new Student();
        Student s3=new Student();
        System.out.println(Student.count);

        System.out.println(add(5,5));
    }
    // Static Method
    static int add(int a,int b){
        return a+b;
    }
}
