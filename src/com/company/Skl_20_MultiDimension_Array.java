package com.company;

public class Skl_20_MultiDimension_Array {
    public static void main(String[] args) {
        int [][] flats=new int[2][3];
        flats[0][0]=001;
        flats[0][1]=002;
        flats[0][2]=003;
        flats[1][0]=101;
        flats[1][1]=102;
        flats[1][2]=103;
        for(int i=0;i<flats.length;i++){
            for(int j=0;j<flats[i].length;j++){
                System.out.print(flats[i][j]);
                System.out.print(" ");
            }
            System.out.println();
        }
        System.out.println("Reverse element");
        // Reverse the array with mid value approach
        int[] a={1,2,3,4,5};
        int l=a.length;
        int n=Math.floorDiv(l,2);
        for(int i=0;i<n;i++){
            a[i]=a[i]+a[l-i-1];
            a[l-i-1]=a[i]-a[l-i-1];
            a[i]=a[i]-a[l-i-1];
        }
        for (int i = 0; i < l; i++) {
            System.out.print(a[i]+" ");
        }
    }
}
