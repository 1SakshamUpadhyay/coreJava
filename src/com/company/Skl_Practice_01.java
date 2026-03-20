package com.company;
import java.util.Scanner;

public class Skl_Practice_01 {
    public static void main(String[] args) {
        // write a program which asks user to enter his name
        // and greets them with 'Hello <name> have a good day' text
        System.out.println("Enter your name:");
        Scanner s = new Scanner(System.in);
        String name=s.nextLine();  // until the user press enter it will take whole line string
        System.out.println("Hello "+name+" have a good day");

        //write a java code to detect whether a number entered
        // the user is integer or not
        boolean b1=s.hasNextInt(); //ask for integer value to check
        System.out.println(b1);     //if satisfy returns true
    }
}
