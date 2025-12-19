package ClassesAndObjects;           
 //next()
 //Reads only one word (until a space, tab, or newline is found).Stops reading when it hits a space.It cannot read sentences with spaces.
 
 //nextLine()
 //Reads the whole line (everything until you press Enter).Can read multiple words or sentences.Includes spaces between words.
import java.util.Scanner;
class Calculator{
    public int add(int a,int b){
        return a+b;
    }

    public int sub(int a,int b){
        return a-b;
    }

    public int mul(int a,int b){
        return a*b;
    }

    public int div(int a,int b){
        return a/b;
    }

    
}

class Demo2{
    public static void main(String[] args) {
        Calculator calculator = new Calculator();
        Scanner scanner = new Scanner(System.in);  //Think of System.in as a wire connecting the keyboard to your program.
                                                   //Input stream

        System.out.println("Enter the number fo addition:");
        int a1 = scanner.nextInt();
        int a2 = scanner.nextInt();

        System.out.println("Enter the number for the subtraction:");
        int s1 = scanner.nextInt();
        int s2 = scanner.nextInt();

        System.out.println("Enter the number or the multiplication:");
        int m1 = scanner.nextInt();
        int m2 = scanner.nextInt();

        System.out.println("Enter the number for division:");
        int d1 = scanner.nextInt();
        int d2 = scanner.nextInt();

        int addition=calculator.add(a1,a2);
        int subtraction = calculator.sub(s1, s2);
        int division = calculator.div(d1,d2);
        int multiplication = calculator.mul(m1, m2); 


        

        System.out.println("\nResults:");
        System.out.println("The result of the addition is: " + addition);
        System.out.println("The result of the subtraction is: " + subtraction);
        System.out.println("The result of the multiplication is: " + multiplication);
        System.out.println("The result of the division is: " + division);

        scanner.close();
    }
}