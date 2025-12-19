package JavaMethods.StaticMethods;
import java.util.*;

class Main{
    static void age(int age){
        if(age<18){
            System.out.println("you are not eligible!");
        }
        else{
            System.out.println("you are eligible!");
        }

    }
}
class Demo3{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter your age");
        int age = sc.nextInt();
        Main.age(age);
       
        sc.close();
        
    }
}
