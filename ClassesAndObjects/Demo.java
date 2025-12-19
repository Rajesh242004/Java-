package ClassesAndObjects;
class Car{
    String name;
    String color;
    long price;

    public void showDetails(){
        System.out.println("The name of the car is "+name+" and its color is "+color+" and the grand price of the car is "+price);
    }
}
public class Demo {
    public static void main(String[] args) {
        Car car = new Car();
        car.name="BMW";
        car.color="black";
        car.price=500000;

        Car car2 = new Car();
        car2.name="volvo";
        car2.color="violet";
        car2.price=120000;

        car.showDetails();
        car2.showDetails();
    }
}
