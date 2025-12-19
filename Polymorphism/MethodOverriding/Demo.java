package Polymorphism.MethodOverriding;
//method overrding or dynamic or runtime Overriding → same method name, same parameters, different implementation in subclass.

class Vehicle{
    public void sound(){
        System.out.println("Vehical is started");
    }
}
class Bike extends Vehicle{
    public void sound(){
        System.out.println("Bike is started");
    }
}
public class Demo {

    public static void main(String[] args) {
        
        Vehicle vehicle = new Bike();
        vehicle.sound();
    }
    
}
