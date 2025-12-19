package OOPS.Abstract;

abstract class Vehicle{
    public abstract void startEngine();
}
class Car extends Vehicle{
    @Override
    public void startEngine(){
        System.out.println("car engine is strated");
    }
}
class Bike extends Vehicle{
    @Override
    public void startEngine(){
        System.out.println("Bike is started");
    }
}
class Demo2{
    public static void main(String[] args) {
        Vehicle vh = new Car();
        vh.startEngine();
       // Vehicle VH = new Bike();
        //VH.startEngine();
    }
}
