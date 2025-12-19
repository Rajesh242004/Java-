package OOPS.String;

public class Format {
    public static void main(String[] args) {
        String myStr = "Hello %s! one kilobyte is %d bytes.";
        String result = String.format(myStr, "World",1024);
        System.out.println(result);
    }
}
