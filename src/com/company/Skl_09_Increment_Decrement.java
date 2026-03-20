package com.company;

public class Skl_09_Increment_Decrement {
    public static void main(String[] args) {
        // Data types combination
        byte x=5;
        int y=6;
        short z=8;
        int a=y+z;
        float b=6.54f+x;
        System.out.println(a);
        System.out.println(b);

        // Increment & Decrement operators
        int i=56;
        System.out.println(i++);
        System.out.println(i);
        System.out.println(++i);
        System.out.println(i);

        // Quiz
        int s=7;
        System.out.println(++s*8);
        char ch='a';
        System.out.println(++ch);
    }
}
