package Threads.Runnable;

class Car implements Runnable{
    public void run(){
        System.out.println("Car is starting...");
    }
}
class Demo{
    public static void main(String[] args) {
        Car car = new Car();
        Thread thread = new Thread(car);
        thread.start();
    }
}