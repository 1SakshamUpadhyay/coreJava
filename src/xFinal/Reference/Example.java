package xFinal.Reference;

class Student{
    public int id;
}
public class Example {
    public static void main(String[] args) {
        Student s=new Student();
        s.id=1;
        System.out.println(s.id+" now become:"+"\t");
        fun(s);
        System.out.println(s.id);
    }
    public static void fun(Student a){
        a.id=2;
    }
}
