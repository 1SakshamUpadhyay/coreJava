package xFinal.InnerClass;

public class Test {
    public static void main(String[] args) {
        Car_Type1 car=new Car_Type1("Safari");
        Car_Type1.Engine eng=car.new Engine();
        eng.start();
        eng.stop();

        Computer_Type2 com=new Computer_Type2("Lenovo","2025","AMD Ryzen");
        com.getOs().displayinfo();
        Computer_Type2.USB usb= new Computer_Type2.USB("Type-C");
        usb.displayinfo();

        ShoppingCart_Type3 sh=new ShoppingCart_Type3(100);
        CreditCard cd=new CreditCard();
        sh.paymentprocess(cd);

        // Anonymous Inner class -> In case of interface we will use or when we are extending a class
        sh.paymentprocess(new Paykaro() {
            @Override
            public void pay(double amount) {
                System.out.println("Dhan :"+amount);
            }
        });

        Hotel_Type4 ht=new Hotel_Type4(10,5);
        ht.reserve("King",5);
    }
}
