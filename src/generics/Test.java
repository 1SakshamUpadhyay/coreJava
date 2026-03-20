package generics;

enum Day{
    SUNDAY,MONDAY,TUESDAY,WEDNESDAY,THRUSDAY,FRIDAY,SATURDAY
}
public class Test {
    public static void main(String[] args) {
        Day d=Day.MONDAY;
        System.out.println(d.name());
        // Day d1="Monday";  ->Auto Type safety is there
    }
}
