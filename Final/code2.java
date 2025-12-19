package Final;
import java.util.Scanner;
final class Calc{
    public void show(){
        System.out.println("in computer");
    }
    public int add(int num1,int num2){
        return num1+num2;
    }

}
//class AdvCalc extends Calc{
//shows error because the class in the final keyword
//}
class code2{
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the value of a: ");
        int a = sc.nextInt();
        System.out.println("Enter the value of b: ");
        int b = sc.nextInt();

        Calc obj = new Calc();
        obj.show();
        System.out.println("The value of "+a+" and "+b+" is "+obj.add(a,b));
    } 
}