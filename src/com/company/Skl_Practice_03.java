package com.company;

public class Skl_Practice_03 {
    public static void main(String[] args) {
        // Q1
        String name="Modi Ji";
        System.out.println(name.toLowerCase());

        // Q2
        String a=" hello world ";
        System.out.println(a.replace(' ','_'));

        // Q3
        String letter="Dear <|name|>,Trans a lot";
        letter=letter.replace("<|name|>","name");
        System.out.println(letter);

        // Q4
        String mstring="hi, hello  khana khake jane!";
        System.out.println(mstring.indexOf(" "));
        System.out.println(mstring.indexOf("  "));
    }
}
