package Basics.Loop.BreakContinue;

public class Demo2 {
    public static void main(String[] args) {
        int a=1;
        while(a<=10){
            if(a==5){
                break;
            }
            System.out.println(a);
            a++;
        }
    }
    
}
