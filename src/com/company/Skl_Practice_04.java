package com.company;
import java.util.Scanner;

public class Skl_Practice_04 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        // Question 1
        /*byte m1,m2,m3;
        System.out.println("Enter the marks of Maths:");
        Scanner sc=new Scanner(System.in);
        m1=sc.nextByte();

        System.out.println("Enter the marks of DSA:");
        m2=sc.nextByte();

        System.out.println("Enter the marks of OS:");
        m3=sc.nextByte();

        float avg=(m1+m2+m3)/3f;
        if(avg>=40 && m1>33 && m2>33 && m3>33){
            System.out.println("You pass this exam");
        }
        else{
            System.out.println("better luck next time");
        }

        // Question 2
        float tax=0;
        float income=sc.nextFloat();
        if(income<=2.5f){
            tax=tax+0;
        }
        else if(income>2.5f && income<=5f){
            tax=tax+0.05f*(income-2.5f);
        }
        else if(income>5f && income<=10.0f){
            tax=tax+0.2f*(income-5.0f);
            tax=tax+0.05f*(5.0f-2.5f);
        }
        else if(income>10.0f){
            tax=tax+0.3f*(income-10.0f);
            tax=tax+0.05f*(5.0f-2.5f);
            tax=tax+0.2f*(10.0f-5.0f);
        }
        System.out.println(tax);
    }
        //Question 3
        int day=sc.nextInt();
        switch(day){
            case 1-> System.out.println("Monday");
            case 2-> System.out.println("Tuesday");
            case 3-> System.out.println("Wednesday");
            case 4-> System.out.println("Thursday");
            case 5-> System.out.println("Friday");
            case 6-> System.out.println("Saturday");
            case 7-> System.out.println("Sunday");
            default -> System.out.println("no day");
        }*/
        // Question 4
        int year=sc.nextInt();
        if(year%4==0 && year%100!=0 || year%400==0){
            System.out.println(year);
        }
        else{
            System.out.println("Not a leap year");
        }
    }
}
