package Basics.Loop;

public class forloop {
    public static void main(String[] args) {
        for(int i=1;i<=5;i++){
            System.out.println("java"+i);
            for(int j=1;j<=5;j++){
                System.out.println("program");
            }
        }
    
        for(int a=1;a<=5;a++){
            
            for(int b=1;b<=a;b++){
                System.out.print(a);
            }System.out.println();
        } 
        for(int x=5;x>=1;x--){
            for(int y=1;y<=x;y++){
                System.out.print(y);
            }System.out.println();
        }
        for(int c=1;c<=5;c++){
            for(int d=1;d<=c;d++){
                System.out.print((char)+(d+64));
            }System.out.println();
        }
    }
    
}
