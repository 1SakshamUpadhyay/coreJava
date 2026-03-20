package com.company;
import java.util.Scanner;

public class Skl_05_TakingInput {
    public static void main(String[] args) {
        System.out.println("Taking Input From the User");
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter number 1");
        //int a=sc.nextInt();
        float a=sc.nextFloat();
        System.out.println("Enter number 2");
        //int b=sc.nextInt();
        float b=sc.nextFloat();
        float sum=a+b;
        System.out.println("The Sum Of these numbers is:");
        System.out.println(sum);
        String str=sc.next();   // whatever we written in one word that will be consider
        System.out.println(str);
    } 
}
