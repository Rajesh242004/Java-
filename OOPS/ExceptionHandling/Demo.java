package OOPS.ExceptionHandling;
class Demo{
    public static void main(String[] args) {
        int a = 10;
        int b = 0;

        try{
            int ans = a/b;
            System.out.println("Answer: "+ans);
        }
        catch(ArithmeticException e){
            System.out.println(" Exception Found:" +e.getMessage());
        }
        finally{
            System.out.println("No exception");
        }
    }
}