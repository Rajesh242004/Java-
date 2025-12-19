package Inheritance;   //hierarchical
class Animal{
    public void sound(){
        System.out.println("Animals will make sound");
    }
}
class Dog extends Animal{
    public void sound(){
        System.out.println("dogs will bark");
    }
}
class Cat extends Animal{
    public void sound(){
        System.out.println("cats will meow");
    }
}
public class Demo2 {
    public static void main(String[] args) {
        
        Animal animal = new Dog();
        animal.sound();

        Animal animal2 = new Cat();
        animal2.sound();

        Animal animal3 = new Animal();
        animal3.sound();
    }
}
