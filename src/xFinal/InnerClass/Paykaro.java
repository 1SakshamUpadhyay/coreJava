package xFinal.InnerClass;

public interface Paykaro {
    void pay(double amount);
}
class CreditCard implements Paykaro{
    @Override
    public void pay(double amount){
        System.out.println("Total amount:"+amount);
    }
}
