package oops;

class Workers{
    int id;
    int salary;
    String name;
    public void display(){
        System.out.println("The id:"+id);
        System.out.println("The name is:"+name);
    }
    public void getsalary(){
        System.out.println("The salary is:"+salary);
    }
}
public class Skl_25_Custom_Class {
    public static void main(String[] args) {
        System.out.println("This is our custom class");
        Workers luv=new Workers();   // Instantiating a new Employee object
        //Setting the Attribute
        luv.id=10;
        luv.name="Saku";
        luv.salary=50;
        //Printing the Attribute
        //System.out.println(luv.id);
        //System.out.println(luv.name);

        //Calling the function
        luv.display();
        luv.getsalary();
    }
}
