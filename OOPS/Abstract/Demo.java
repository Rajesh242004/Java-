package OOPS.Abstract;

abstract class car{
    public abstract void show();
    public abstract void display();
}
class SuperCar extends car{
    public void show(){
        System.out.println("in car show");
    }
    public void display(){
        System.out.println("in display");
    }
}
class Demo{
    public static void main(String[] args) {
        car car = new SuperCar();
        car.display();
        car.show();
    }
}