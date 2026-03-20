package com.company;
import java.util.Scanner;

public class Skl_Practice_07 {
    /* Q2 static void pattern1(int n){
        for(int i=0;i<n;i++){
            for(int j=0;j<i+1;j++){
                System.out.print("*");
            }
            System.out.println();
        }
    }*/
    /* Q3 static int sum(int n){
        if(n==1){
            return 1;
        }
        else{
            return n+sum(n-1);
        }
    }*/
    /* Q4 static void pattern2(int n){
        for(int i=0;i<n;i++){
            for(int j=0;j<n-i;j++){
                System.out.print("*");
            }
            System.out.println();
        }
    }*/
    /* Q5 static int fibo(int n){
        //int a=0,b=1,c;
        if(n==1){
            return 0;
        } else if (n==2) {
            return 1;
        } else{
            return fibo(n-1)+fibo(n-2);
        }
    }*/
    /* Q6 static void patrec1(int n){
        if(n>0){
            patrec1(n-1);
            for(int i=0;i<n;i++){
                System.out.print("*");
            }
            System.out.println();
        }
    }*/
    /* Q7 static void patrec2(int n){
        if(n>0){
            for(int i=0;i<n;i++){
                System.out.print("*");
            }
            System.out.println();
            patrec2(n-1);
        }
    }*/
    public static void main(String[] args) {
        /*Question 1
        int n;
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number: ");
        n = sc.nextInt();

        System.out.println("Table of " + n + " is:");
        for(int i = 1; i <= 10; i++) {
            System.out.println(n + " x " + i + " = " + (n * i));
        }
        sc.close(); */ //It's a good practice to close the scanner

        //Question 2
         //pattern1(4);

        //Question 3
        //int a=sum(10);
        //System.out.println(a);

        //Question 4
        //pattern2(4);

        //Question 5
        //int c=fibo(5);
        //System.out.println(c);

        //Question 6
        //patrec1(4);

        //Question 7
        //patrec2(4);
    }
}
