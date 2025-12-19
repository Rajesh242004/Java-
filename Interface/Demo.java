package Interface;

interface Animal{
    void sound();

    default void sleep() {  // default method (Java 8+)
        System.out.println("Sleeping...");
    }
}
class Dog implements Animal{
    public void sound(){
        System.out.println("dogs make sound");
    }
}

public class Demo {
    public static void main(String[] args) {
         Animal animal = new Dog();
         animal.sound();
         animal.sleep();
    }
}
