package LambdaExpression;

@FunctionalInterface
interface Calculator{
    int add(int a,int b);
}

public class Demo2 {
    public static void main (String args[]){
        Calculator calc = (a,b) -> a+b;
        System.out.println("Sum of two numbers is: "+calc.add(5,5));  
}
}
