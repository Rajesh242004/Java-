package OOPS.AllConceptsPractice.Abstraction;

abstract class Animal{
    public abstract void sound();

    public void show(){
        System.out.println("this is abstarct class");
    }

}
class Dog extends Animal{
    public void sound(){
        System.out.println("dog barks");
    }
}
class Cat extends Animal{
    public void sound(){
        System.out.println("cat meow");
    }
}
class Demo{
    public static void main(String[] args) {
        Animal animal = new Dog();
        animal.sound();

        Animal animal2 = new Cat();
        animal2.sound();
    }
}