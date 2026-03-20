package xFinal;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Scanner;

public class Skl_71_File {
    public static void main(String[] args) {

        // Code to create a file
        /*
        File f=new File("Skl_Hend.txt");
        try {
            f.createNewFile();
        } catch (IOException e) {
            System.out.println("Unable to create a file");
            //throw new RuntimeException(e);
            e.printStackTrace();
        }
        */

        // Code to write to a file
        /*
        try {
            FileWriter fw=new FileWriter("Skl_Hend.txt");
            fw.write("Hello World!.\nThis is my first file2");
            fw.close();
        } catch (IOException e) {
            //throw new RuntimeException(e);
            e.printStackTrace();
        }
        */

        // Code to read a file
        /*
        File f=new File("Skl_Hend.txt");
        try {
            Scanner sc=new Scanner(f);
            while (sc.hasNextLine()){
                String line=sc.nextLine();
                System.out.println(line);
            }
            sc.close();
        } catch (FileNotFoundException e) {
            // throw new RuntimeException(e);
            e.printStackTrace();
        }
         */

        // Code to Delete a file
        File f=new File("Skl_Hend.txt");
        if(f.delete()){
            System.out.println("Deleted filename:"+f.getName());
        }
        else {
            System.out.println("Sorry");
        }
    }
}
