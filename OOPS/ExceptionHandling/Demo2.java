package OOPS.ExceptionHandling;

public class Demo2 {

    public static void main(String[] args) {
         int m = 10;
         int n = 0;

         try{
            int result = m/n;
            System.out.println(result);
         }
         catch(Exception e){
            System.out.println(e);
         }
         finally{
            System.out.println("used exception to find the error");
         }
    }
}