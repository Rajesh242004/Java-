package Threads;
class Car extends Thread{
    public void run(){
        System.out.println("engine is starting..");
    }
}
public class Demo {

    public static void main(String[] args) {
        
        Car car = new Car();
        car.start();
    }
    
}
