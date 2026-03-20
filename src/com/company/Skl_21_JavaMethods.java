package com.company;

public class Skl_21_JavaMethods {
    static void telljoke(){          // void data type doesn't return any value
        System.out.println("Hello world!\n"+"India is my country "+"all Indians are my brother and sister");
    }
    static void change2(int arr[]){   // pass as refernce to make change in the value
        arr[0]=50;
    }
     static int logic(int x,int y){
        int z;
        if(x>y){
            z=x+y;
        }
        else{
            z=(x+y)*5;
        }
        return z;
    }
    public static void main(String[] args) {
        int a=5,b=7,c;
        // here we are creating object for our class
        /*Skl_21_JavaMethods obj=new Skl_21_JavaMethods();
        c=obj.logic(a,b);*/
        c=logic(a,b);
        System.out.println(c);
        int a1=5,b1=1,c1;
        c1=logic(a1,b1);
        System.out.println(c1);

        //Passing array as an reference to change the value
        int marks[]={58,89,23,12};
        change2(marks);
        System.out.println("The value of x:"+marks[0]);

        //calling void function
        telljoke();
    }
}
