package xFinal.FinalKeyword;

// Final Class Cannot be extended
final class Test extends Help { // Corrected syntax
    int speed;

    // Constructor to set the value of speed once
    public Test() {
        this.speed = Value.speed; // Assigning interface speed (100)
    }
    // Final Method cannot be overridden
//    @Override
//    public void Airbags(){
//        System.out.println("3 Airbags!");
//    }
}

public class Skl_79_TestOfFinal {
    public static void main(String[] args) {
        Test t = new Test();

        // Accessing pi from Help class
        System.out.println("Final value of pi from Help class: " + Help.pi);

        System.out.println("Speed is set to: " + t.speed); // Should print 100
        t.increment(); // Confirm that speed remains 100

        System.out.println("Total Airbags:"+t.Airbags(2));  // It will print pi value instead of 4 airbags only
    }
}
