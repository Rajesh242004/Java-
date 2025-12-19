package DEMO;
import java.util.Scanner;
class Basic{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the value of a: ");
        int a = sc.nextInt();

        System.out.println("Enter the value of b: ");
        int b = sc.nextInt();

        int result = a+b;
        System.out.println("The sum of "+a+ " and " +b+ " is " +result);

        sc.close();

    }
}