package OOPS.Interface;
interface A{
    void run();
    void show();
}
interface B{
    void sleep();
}
interface C extends B{

}
class D implements C,A{
    public void run(){
        System.out.println("running");
    }
    public void show(){
        System.out.println("in show ");
    }
    public void sleep(){
        System.out.println("sleeping");
    }
}
class Demo extends D{
    public static void main(String[] args) {
        A obj = new D();
        obj.run();
        obj.show();
        
        C obj1 = new D();
        obj1.sleep();
    }
}
    
