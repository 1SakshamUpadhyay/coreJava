package com.company;

public class Skl_10_Strings {
    public static void main(String[] args) {
        //String name=new String("Saksham"); Strings are immutable
        // String is a class in java but we can use as a datatype
        String name="Saksham";
        System.out.print("Enter your name:");  // for no space
        System.out.println(name);  // It will give extra line space

        // printf() and format() -> here we can use either way in this also no space
        int a=10;
        float b=5.6456f;
        System.out.printf("The value of a is %d and value of b is %.2f",a,b);
    }
}
