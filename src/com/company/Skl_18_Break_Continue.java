package com.company;

public class Skl_18_Break_Continue {
    public static void main(String[] args) {
        /* Break
        int n=5;
        for(int i=1;i<n;i++){
            System.out.println(i);
            System.out.println("Java is great");
            if(i==3){
                System.out.println("Bye");
                break;
            }
        }
        System.out.println();*/
        //Continue
        for(int i=1;i<5;i++){
            if(i==3){
                System.out.println("Bye");
                continue;
            }
            System.out.println(i);
            System.out.println("Java is great");
        }
    }
}
