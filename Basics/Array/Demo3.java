package Basics.Array;

public class Demo3 {
    public static void main(String[] args) {
        int num[][] = {{1,2,3,4,},{5,6,7,}};
        for(int[] i:num){
            for(int number:i){
                System.out.println(number);
            }
        }
    }
}
