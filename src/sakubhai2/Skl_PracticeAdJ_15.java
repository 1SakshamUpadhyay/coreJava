package sakubhai2;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashSet;

public class Skl_PracticeAdJ_15 {
    public static void main(String[] args) {
        // Q1
        ArrayList<String> ar=new ArrayList<>();
        ar.add("S1");
        ar.add("S2");
        ar.add("S3");
        ar.add("S4");
        ar.add("S5");
        for (Object o:ar){
            System.out.println(o);
        }

        // Q2
        HashSet<Integer> hs=new HashSet<>();
        hs.add(11);
        hs.add(12);
        hs.add(24);
        hs.add(6);
        hs.add(40);
        hs.add(6);
        System.out.println(hs);

        // Q3
        Date d=new Date();
        System.out.println(d.getHours()+":"+d.getMinutes()+":"+d.getSeconds());

        // Q4
        LocalDateTime ldt=LocalDateTime.now();

        DateTimeFormatter df=DateTimeFormatter.ofPattern("dd-MM-yyyy -- E - H:m - a");
        String mydate=ldt.format(df);
        System.out.println(mydate);
    }
}
