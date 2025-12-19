package ExceptionHandling;

public class Demo {
    public static void main(String[] args) {
        int a = 10;
        int b = 0;

        try{
            int result = a/b;
            System.out.println(result);
        }
        catch(ArithmeticException e){
            System.out.println("Exception found: "+e.getMessage());
        }
        finally{
            System.out.println("Exception check has been done");
        }
    }
}
