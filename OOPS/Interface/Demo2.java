package OOPS.Interface;

import java.util.ArrayList;
import java.util.List;

interface Payment {
    void pay(double amount);
    String getPaymentType();
}
class CreditCardPayment implements Payment {
    private String cardNumber;

    public CreditCardPayment(String cardNumber) {
        this.cardNumber = cardNumber;
    }

    @Override
    public void pay(double amount) {
        System.out.println("Paid ₹" + amount + " using Credit Card: " + cardNumber);
    }

    @Override
    public String getPaymentType() {
        return "Credit Card";
    }
}
class UpiPayment implements Payment {
    private String upiId;

    public UpiPayment(String upiId) {
        this.upiId = upiId;
    }

    @Override
    public void pay(double amount) {
        System.out.println("Paid ₹" + amount + " using UPI: " + upiId);
    }

    @Override
    public String getPaymentType() {
        return "UPI";
    }
}
public class Demo2 {
    public static void main(String[] args) {
        
        List<Payment> paymentMethods = new ArrayList<>();

       
        paymentMethods.add(new CreditCardPayment("1234-5678-9876-5432"));
        paymentMethods.add(new UpiPayment("user@upi"));

        
        for (Payment method : paymentMethods) {
            System.out.println("Payment Type: " + method.getPaymentType());
            method.pay(1500.0);
            System.out.println("-------------------------");
        }
    }
}
