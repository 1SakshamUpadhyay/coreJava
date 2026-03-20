package com.company;

public class Skl_Practice_05 {
    public static void main(String[] args) {
        //Q1
        for (int i = 4; i >= 0; i--) {
            for (int j = 0; j < i; j++) {
                System.out.print("*");
            }
            System.out.print("\n");
        }

        //Q2
        int sum = 0;
        int n = 5;
        for (int i = 0; i < n; i++) {
            sum += i + 2;
        }
        System.out.println(sum);

        //Q3
        for (int i = 1; i <= 10; i++) {
            System.out.printf("Table of %dx%d=%d\n", n, i, n * i);
        }
        System.out.println();
        //Q4
        for (int i = 10; i >= 1; i--) {
            System.out.printf("Table of %dx%d=%d\n", n, i, n * i);
        }

        //Q5
        int i = 1;
        int fact = 1;
        while (i<=n) {
            fact = i * fact;
            i++;
        }
        System.out.println(fact);

        //Q6
        int s=n;
        while(s>0){
            int p=0;
            while(p<s){
                System.out.print("*");
                p++;
            }
            System.out.print("\n");
            s--;
        }
    }
}
