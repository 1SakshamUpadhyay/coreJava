package xFinal.InnerClass;

public class ShoppingCart_Type3 {

    private double tamount;

    public ShoppingCart_Type3(double tamount) {
        this.tamount = tamount;
    }

    public void paymentprocess(Paykaro rupee){
        rupee.pay(tamount);
    }
}
