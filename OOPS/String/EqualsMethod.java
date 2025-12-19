package OOPS.String;

public class EqualsMethod {
    public static void main(String[] args) {
        String a = new String("java");
        String b = "java";

        if(a==b){
            System.out.println("a and b are equal in a==b");
        }
        else if(a.equals(b)){
            System.out.println("a and b are equal in equals method");
        }
        else{
            System.out.println("Not equal");
        }
    }
}
