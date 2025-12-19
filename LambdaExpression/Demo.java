package LambdaExpression;

@FunctionalInterface
interface Greetings{
    void sayHello();
}

public class Demo{
    public static void main(String[] args) {
        Greetings greet = () -> {
            System.out.println("Hello from Java's lambda");
        };
        greet.sayHello();
    }
}