package OOPS.String;

public class Split {
    public static void main(String[] args) {
        String myStr = "This is , a java programming language!!";
        String regex = "[,\\.\\!!s]";
        String[] myArray = myStr.split(regex);
        for(String a : myArray){
            System.out.println(a);
        }
    }
}
