package xFinal;

public class Skl_74_Runnable_Lambdas {
    public static void main(String[] args) {

        // Anonymous class Implementation
        Thread mt=new Thread(new Runnable() {
            @Override
            public void run() {
                System.out.println("Runnable interface is running");
            }
        });

        // Lambda Expression Implementation
        Thread lt=new Thread(()-> System.out.println("Lambda Expression is used"));
        lt.start();
    }
}
