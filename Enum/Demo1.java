package Enum;
import java.util.*;
enum Status{
    Running ,Failed,Pending,Success
}
class Demo1{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the status:");
        String status = sc.nextLine();
        switch(status){
            case "Running":
            System.out.println("All good");
            break;
            case "Failed":
            System.out.println("Try again");
            break;
            case "Pending":
            System.out.println("Please wait");
            break;
            case "Success":
            System.out.println("Good");
            break;
            default:
            System.out.println("Enter the valid status!");




        }
        sc.close();

    }
} 
