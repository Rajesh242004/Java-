package OOPS.InnerClass;

class A{
    public void show(){
        System.out.println("in superclasss...");
    }
}

public class Demo2 {
    public static void main(String[] args) {
        A obj  = new A(){
            public void config(){
                System.out.println("it is in configuration");
            }
            public void show(){
                config();
            }
            
        };
        obj.show();
    }
}
