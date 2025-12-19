package ExceptionHandling.ThrowAndThrows;
import java.util.Scanner;
class InvalidAgeException extends Exception{
    public InvalidAgeException(String message){
        super(message);
    }
}
class Demo{
    public static void checkAge(int age) throws InvalidAgeException{
        if(age<18){
            throw new InvalidAgeException("Access Denied");
        }
        else{
            System.out.println("Access granted");
        }
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Enter your age: ");
        int age = scanner.nextInt();

        try{
            checkAge(age);
        }
        catch(InvalidAgeException e){
            System.out.println("Exception caugth: "+e.getMessage());
            e.printStackTrace(); //shows where the exception has been caugth
        }
        finally{
            System.out.println("Age check is done");
        }
        scanner.close();
    }
}