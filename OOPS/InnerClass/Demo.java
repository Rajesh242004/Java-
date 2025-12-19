package OOPS.InnerClass;

class A{
    public void show(){
        System.out.println("in superclass ");
    }
    public void run(){
        System.out.println("run from subclass");
    }
}

public class Demo {
    public static void main(String[] args) {
        A obj = new A(){
            public void show(){
                System.out.println("in subclass");
            }
            public void run(){
                for(int i=1;i<=5;i++){
                    System.out.println("subclass is overridden");
                }
            }
        };
        obj.show();
        obj.run();
    }
}
