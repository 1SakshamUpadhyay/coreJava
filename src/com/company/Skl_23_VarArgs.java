package com.company;

public class Skl_23_VarArgs {
    static int add(int a,int ...arr){
        int result=a;
        for(int i:arr){
            result+=a;
        }
        return result;
    }
    static int sum(int ...arr){
        int result=0;
        for(int a:arr){
            result+=a;
        }
        return result;
    }
    public static void main(String[] args) {
        System.out.println("The sum of nothing:"+add(2));
        System.out.println("The sum of 3 nd 4:"+sum(3,4));
        System.out.println("The sum of 3,4 and 5:"+sum(3,4,5));

    }
}
