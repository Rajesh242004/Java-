package Inheritance;

class Animal{
    public void sound(){
        System.out.println("Animals will make sound");
    }
}
class Dog extends Animal{
    public void bark(){
        System.out.println("Dogs will bark");
    }
}
class Cat extends Dog{
    public void meow(){
        System.out.println("cats will meow");
    }
}
class Demo{
    public static void main(String[] args) {
        Cat cat = new Cat();
        cat.sound();
        cat.bark();
        cat.meow();
        
    }
}