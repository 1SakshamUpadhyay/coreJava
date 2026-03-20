package xFinal.StaticKeyword;

class Student{
    public static int count=0; // Static variable save the memory and share by all students
    public Student(){
        count++;
    }
    static{
        count=10;
        System.out.println("Hello");
    }

    private int id;
    private String name;
    public int age;

    public int getId() {
        return id;
    }
    public void setId(int id) {
        this.id = id;
    }
    public String getName() {
        return name;
    }
    public void setName(String name) {
        this.name = name;
    }
    public int getAge() {
        return age;
    }
    public void setAge(int age) {
        this.age = age;
    }
}
public class Skl_76_Static_Keyword {
    public static void main(String[] args) {
        System.out.println("Static keyword implementation while using Test Class");
    }
}
