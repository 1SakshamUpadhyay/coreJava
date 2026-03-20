package sakubhai2;

class Book{

}
class Student{

}
public class Skl_54_NeedOf_Collection {
    public static void main(String[] args) {
        //Limitation of an Array
        /* 1. Array are fixed in size
        2. Array can hold only homogeneous data element
        3.Ready made APIs support is not available in java
         */
        //Object class
        Object[] obj=new Object[10];
        obj[0]=new Book();
        obj[1]=new Student();
        System.out.println(obj[0]);
    }
}
