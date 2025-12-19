package JavaMethods.StaticMethods.Recursion;  //Method or Function which repeat itself
import java.util.*;

class Calc{
    static int factorial(int n){
        if(n==0||n==1){
            return 1;
        }
        else{
            return n*factorial(n-1);
        }
    }
}
class Demo{
    public static void main(String[] args) {
        Scanner sc  = new Scanner(System.in);
        System.out.println("Enter the number:");
        int num = sc.nextInt();
        int result = Calc.factorial(num);
        System.out.println("The factorial of given number is: "+result);
        sc.close();
    }
}
