package JavaMethods.StaticMethods;
import java.util.*;

class Main{
    static int add(int a,int b){
        return a+b;
    }
}
class Demo4{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the value of a:");
        int a = sc.nextInt();
        System.out.println("Enter the value of b:");
        int b = sc.nextInt();
        int result=Main.add(a,b);
         System.out.println("The result is: "+result);
        sc.close();
    }
}
