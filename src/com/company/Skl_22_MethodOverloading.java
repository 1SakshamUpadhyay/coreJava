package com.company;

public class Skl_22_MethodOverloading {
    static void foo(){
        System.out.println("Good morning dude");
    }
    static void foo(int a){
        System.out.println("Good morning "+a+" bro");
    }

    public static void main(String[] args) {
        foo();
        foo(2);
    }
}
