package Polymorphism.MethodOverloading;
//method overloading or complie time or static Overloading → same method name, different parameters.

class Calculator{
    public int add(int a,int b){
        return a+b;
    }

    public double add(double a,double b){
        return a+b;
    }
}
public class Demo {

    public static void main(String[] args) {
        
        Calculator calculator = new Calculator();

        int num1 = 10;
        int num2 = 20;
        int result = calculator.add(num1, num2);
        System.out.println(result);

        double num3 = 3.3;
        double num4 = 1.1;
        double result2 = calculator.add(num3, num4);
        System.out.println(result2);

       
    }
    
}
