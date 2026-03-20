package sakubhai2;

import java.util.Calendar;
import java.util.TimeZone;

public class Skl_62_Calendar {
    public static void main(String[] args) {
        Calendar c=Calendar.getInstance(TimeZone.getTimeZone("Asia/India"));
        System.out.println(c.getCalendarType());
        System.out.println(c.getTimeZone());

        // If nothing is mentioned in the Calendar reference like if we give
        // Calendar.getInstance();
        // then sout(c.getTimeZone().getID()) ->
        System.out.println(c.getTimeZone().getID());
        System.out.println(c.get(Calendar.SECOND));
        System.out.println(c.get(Calendar.MINUTE));
        System.out.println(c.get(Calendar.HOUR));
        System.out.println(c.get(Calendar.DATE));
        System.out.println(c.get(Calendar.YEAR));
    }
}
