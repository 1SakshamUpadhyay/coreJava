package com.company;
import java.util.Scanner;

public class Skl_Practice_06_Array {
    public static void main(String[] args) {
        // SUM OF ALL THE ELEMENTS
        /*Q1
        float[] arr={5.5f,7.58f,9.5f,0.15f,90.57f};
        Scanner sc=new Scanner(System.in);
        int sum=0;
        for(int i=0;i<arr.length;i++){
            sum+=arr[i];
        }
        System.out.println(sum);
        */

        // LINEAR SEARCH
        /*Q2
        int[] srr = {1, 2, 3, 4, 5};
        boolean isinarray = false;
        int key = 3;
        for (int i = 0; i < srr.length; i++) {
            if (key == srr[i]) {
                isinarray = true;
                break;
            }
        }
        if (isinarray) {
            System.out.println("Key found");
        } else {
            System.out.println("Key not found");
        }*/

        // SUM OF TWO MATRICES
        /*Q3
        int[][] arr={{1,2,3},{3,4,5}};
        int[][] brr={{2,3,4},{6,7,8}};
        int[][] srr={{0,0,0},{0,0,0}};
        for(int i=0;i<arr.length;i++){
            for(int j=0;j<arr[i].length;j++){
                System.out.println(srr[i][j]=arr[i][j]+brr[i][j]);
            }
        }*/

        // MAXIMUM ELEMENT IN AN ARRAY
        /*Q4
        int[] arr={1,5,7,9,4,3};
        int max=arr[0];
        for(int i=0;i<arr.length;i++){
            if(max<arr[i])
                max=arr[i];
        }
        System.out.println(max);
        */

        // MINIMUM ELEMENT IN AN ARRAY
        /*Q5
        int[] arr={-1,5,7,-9,4,3};
        int min=arr[0];
        for(int i=0;i<arr.length;i++){
            if(min>arr[i])
                min=arr[i];
        }
        System.out.println(min);
        */
    }
}
