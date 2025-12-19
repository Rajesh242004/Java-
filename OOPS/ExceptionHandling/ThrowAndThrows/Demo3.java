package OOPS.ExceptionHandling.ThrowAndThrows;
class InvalidAgeException extends Exception{
    public InvalidAgeException(String message){
        super(message);
    }
}
class Demo3{
    static void validate(int age) throws InvalidAgeException{
        if(age<18){
            throw new InvalidAgeException("Access denied: " );
        }
        else{
            System.out.println("Valid age!");
        }
    }
    public static void main(String[] args) {
        
        try{
            validate(16);
        }
        catch(InvalidAgeException e){
            System.out.println("Exception caugth: "+e.getMessage());
        }
        finally{
            System.out.println("Age check is done!");
        }
    }
}