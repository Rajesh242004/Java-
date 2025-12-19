package OOPS.ExceptionHandling.ThrowAndThrows;

public class Demo {
    public static void checkAge(int age ) throws ArithmeticException{
        if(age<18){
            throw new ArithmeticException("Access denied: You must be above 18 years of old");
        }
        else{
            System.out.println("Access granted");
        }
    }
    public static void main(String [] args){
        try{
            checkAge(16);
        }
        catch(ArithmeticException e){
            System.out.println("Exception Caugth: "+e.getMessage());
        }
        finally{
            System.out.println("Age check completed");
        }
    }
}
