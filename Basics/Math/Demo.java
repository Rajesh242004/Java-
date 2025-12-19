package Basics.Math;

public class Demo {
    public static void main(String[] args) {
        int num1 = 10;
        int num2 = 20;
        int r1 = Math.max(num1,num2);
        int r2 = Math.min(num1,num2);

        System.out.println(r1);
        System.out.println(r2);

        double number = Math.random()*10;
        int number2 = (int)(Math.random()*10);

        System.out.println(number);
        System.out.println(number2);
    }
    
}
