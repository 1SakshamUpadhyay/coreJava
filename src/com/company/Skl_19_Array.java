package com.company;

public class Skl_19_Array {
    public static void main(String[] args) {
        // Method 1 of declaration
        int[] arr=new int[5];
        arr[0]=1;
        arr[1]=5;
        arr[2]=8;
        arr[3]=10;
        arr[4]=15;
        for(int i=0;i<5;i++){
            System.out.print(arr[i]+" ");   //Array Traversal
        }
        System.out.println();
        //Method 2 of declaration
        int[] srr={1,2,3,4,5};
        for(int j=0;j<srr.length;j++){
            System.out.print(srr[j]+" ");
        }
        System.out.println();
        for(int j=srr.length-1;j>=0;j--){
            System.out.print(srr[j]+" ");
        }
        System.out.println();
        // String array
        String[] brr={"Saksham","Harry","Krishna"};
        System.out.println(brr.length);
    }
}
