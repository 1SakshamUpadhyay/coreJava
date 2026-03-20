package oops;
class MyEmployee{
    private int salary;    // To use this we have to create a method to use this modifier
    private String name;

    // This is A simple Constructor Overloading
    public MyEmployee(){
        name="Bye";
        salary=600;
    }
    
    public MyEmployee(String myname,int salary){
        name=myname;
        salary=500;
    }
    public int getSalary(){
        return salary;
    }
    public String getName(){
        return name;
    }
    public void setName(String n){
        this.name=n;
    }
    public void setSalary(int s){
        this.salary=s;
    }
}

public class Skl_27_Constructor {
    public static void main(String[] args) {
        //MyEmployee a=new MyEmployee("hello",500);
        MyEmployee a=new MyEmployee();
        //a.setName("Luv");
        //a.setSalary(200);
        System.out.println(a.getName());
        System.out.println(a.getSalary());
    }
}
