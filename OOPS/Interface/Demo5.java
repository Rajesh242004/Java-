package OOPS.Interface;

interface Payment{
    void pay();
}
class UPI implements Payment{
    @Override
    public void pay(){
        System.out.println("it is upi payment mode");
    }
}
class Cash implements Payment{
    @Override
    public void pay(){
        System.out.println("this is cash payment");
    }
}
class Demo5{
    public static void main(String[] args) {
        Payment pay = new UPI();
        Payment PAY = new Cash();
        PAY.pay();
        pay.pay();
    }
}