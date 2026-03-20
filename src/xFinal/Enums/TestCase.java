package xFinal.Enums;

public class TestCase {
    public static void main(String[] args) {
        System.out.println(Day.Friday);
        System.out.println(Day.Monday);
        Day monday=Day.Monday;
        int ordinal=monday.ordinal();  // returns the index at which monday is there
        System.out.println(ordinal);
        monday.display();

        // valueOf()
        Day enumday=Day.valueOf("Monday");  // name assign whould match the day name
        System.out.println(enumday);

        // values()
        Day[] value=Day.values();
        for (Day i:value){
            System.out.println(i);
        }

        //switch case usage
        Day day=Day.Sunday;

        switch (day){
            case Monday -> System.out.println("Today is monday");
            case Sunday -> System.out.println("Today is sunday");
        }
    }
}
