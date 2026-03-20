package sakubhai2;

import java.util.Date;

public class Skl_61_Date_Time {
    public static void main(String[] args) {
        /*     METHOD-> System.currentTimeMillis();
        // No of years passed since 1 JAN 1970
        System.out.println("Years:"+System.currentTimeMillis()/1000/3600/24/365);

        //No of days passed since 1 JAN 1970
        System.out.println("Days:"+System.currentTimeMillis()/1000/3600/24);

        //No of weeks passed since 1 JAN 1970
        System.out.println("Weeks:"+System.currentTimeMillis()/1000/3600/24/7);

        //No of months passed since 1 JAN 1970
        System.out.println("Months:"+System.currentTimeMillis()/1000/3600/24/30);
         */

        Date d=new Date();
        System.out.println(d);
        System.out.println(d.getTime());

        // Deprecated Methods from current version
        System.out.println(d.getDate());
    }
}
