package Basics.Loop.BreakContinue;

public class Demo {
    public static void main(String[] args) {
        for(int i=1;i<=5;i++){
            if(i==4){
                break;
            }System.out.println(i);
        }
        for(int j=1;j<=10;j++){
            if(j==5){
                continue;
            }System.out.println(j);
        }
    }

    
}
