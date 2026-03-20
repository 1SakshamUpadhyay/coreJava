package sakubhai2;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;

public class Skl_64_JavaTimeAPI {
    public static void main(String[] args) {
        LocalDate ld=LocalDate.now();
        System.out.println(ld);

        LocalTime lt=LocalTime.now();
        System.out.println(lt);

        LocalDateTime ldt=LocalDateTime.now();
        System.out.println(ldt);

        DateTimeFormatter df=DateTimeFormatter.ofPattern("dd-MM-yyyy -- E - H:m - a");
        String mydate=ldt.format(df);
        System.out.println(mydate);
    }
}
