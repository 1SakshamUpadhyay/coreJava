package com.company;
import java.util.Scanner;

public class Skl_13_Conditionals_02 {
    public static void main(String[] args) {
        // Switch Case general
        int age,matches;
        Scanner sc=new Scanner(System.in);
        age=sc.nextInt();
        switch (age){
            case 18:
                System.out.println("you are now become adult");
                break;
            case 22:
                System.out.println("you are going to get a job");
                break;
            case 60:
                System.out.println("you are going to retired");
                break;
            default:
                System.out.println("enjoy your life");
                break;
        }
        // Enhanced Switch case in which it doesn't need break statement
        matches=sc.nextInt();
        switch (matches){
            case 250 ->{
                System.out.println("You played lots of match");
                System.out.println("But as we compared with odi it is less");
            }
            case 100-> System.out.println("You played enough games to play for t20");
            default -> System.out.println("You are a beginner");
        }

        /* Else if
        int age;
        Scanner sc=new Scanner(System.in);
        age=sc.nextInt();
        if (age>=60){
            System.out.println("old age");
        }
        else if (age<60){
            System.out.println("Young person");
        }
        else if (age<18){
            System.out.println("Teenager");
        }
        else{
            System.out.println("baby");
        }*/
    }
}
