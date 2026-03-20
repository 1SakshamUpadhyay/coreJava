package com.company;

public class Skl_24_Recursion {
    static int fact(int n){
        if(n==0 || n==1){
            return 1;
        }
        else{
            return n*fact(n-1);
        }
    }
    public static void main(String[] args) {
        int a=5;
        System.out.println("Factorial "+a+" is "+fact(a));
    }
}
