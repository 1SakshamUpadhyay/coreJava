package com.company;
import java.util.Scanner;

public class Skl_06_Percentage {
    public static void main(String[] args) {
        System.out.println("Enter marks of 5 subjects:");
        Scanner s=new Scanner(System.in);
        float a1=s.nextFloat();
        float a2=s.nextFloat();
        float a3=s.nextFloat();
        float a4=s.nextFloat();
        float a5=s.nextFloat();
        float sum=a1+a2+a3+a4+a5;
        System.out.println(sum);
        float percentage=(sum*100)/500;
        System.out.println(percentage);
    }
}
