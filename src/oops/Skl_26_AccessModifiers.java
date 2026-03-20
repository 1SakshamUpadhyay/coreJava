package oops;
class Employee{
    private int salary;    // To use this we have to create a method to use this modifier
    private String name;

    public int getSalary(){
        return salary;
    }
    public String getName(){
        return name;
    }
    public void setName(String n){
        name=n;
    }
    public void setSalary(int s){
        salary=s;
    }
}
public class Skl_26_AccessModifiers {
    public static void main(String[] args) {
        Employee a=new Employee();
        a.setSalary(50);
        a.setName("Panditji");
        System.out.println(a.getName());
        System.out.println(a.getSalary());
    }
}
