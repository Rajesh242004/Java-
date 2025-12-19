package Constructors;
class Animal{
    public Animal(){
        System.out.println("animal makes sound");
    }
}
class Dog extends Animal{
    public Dog(){
        super();
        System.out.println("dogs will bark");
    }
}
public class Demo3 {

    public static void main(String[] args) {
        
        new Dog();
    }
    
}
