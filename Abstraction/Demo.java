package Abstraction;
abstract class Payment{
    public abstract void payment();

    public void showInfo(){
        System.out.println("payment is under process...");
    }
}
class CreditCard extends Payment{
    public void payment(){
        System.out.println("payment is done using credit card");
    }
}
public class Demo {

    public static void main(String[] args) {
        
        Payment payment = new CreditCard();
        payment.showInfo();
        payment.payment();
    }
    
}
