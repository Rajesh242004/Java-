package Constructors;
abstract class Animal{
    String name;

    public Animal(String name){
        this.name = name;
        System.out.println(name);
    }

    public abstract void sound();

    public void makeSound(){
        System.out.println("Animals sounds");
    }
}
class Dog extends Animal{

    public Dog(String name){
        super(name);
        System.out.println("Dog constuctor called");

    }

    public void sound(){
        System.out.println("dogs bark");
    }
}
public class Demo4 {

    public static void main(String[] args) {
        
        Animal animal = new Dog("Doggy");
        animal.sound();
        animal.makeSound();
    }
    
}
