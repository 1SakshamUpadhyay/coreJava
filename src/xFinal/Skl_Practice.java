package xFinal;


import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Scanner;

public class Skl_Practice {
    public static void main(String[] args) throws IOException {
        File f=new File("name.txt");
        try{
            f.createNewFile();
        }
        catch (Exception e){
            System.out.println(e.getMessage());
        }

        FileWriter fw=new FileWriter("name.txt");
        try{
            fw.write("Skl_Hend.txt");
            fw.close();

            fw=new FileWriter("name.txt",true);
            fw.write("\nThis is a new text");
            fw.close();
        }
        catch (Exception e){
            System.out.println(e.getMessage());
        }

        try{
            Scanner sc=new Scanner(f);
            while(sc.hasNextLine()){
                String line=sc.nextLine();
                System.out.println(line);
            }
        }
        catch (Exception e){
            System.out.println(e.getMessage());
        }

//        File fd=new File("name.txt");
//        if(fd.delete()){
//            System.out.println("Name of the file:"+fd.getName());
//        }
//        else {
//            System.out.println("Error!");
//        }
    }
}
