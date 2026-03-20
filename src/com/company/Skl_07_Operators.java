package com.company;

public class Skl_07_Operators {
    public static void main(String[] args) {
        //Arithmetic operator
        int a=4;
        //modulo operator
        int b=6 % a;
        b+=3;
        System.out.println(b);
        //Comparison operator
        System.out.println(6==8);
        //Logical operator
        System.out.println(63>5 && 63>8);
        //Bitwise operator
        System.out.println(2&3); //binary 2--> 10
        System.out.println(2|3); //binary 3--> 11
        float c=4.8f%1.1f;
        System.out.println(c);
    }
}
