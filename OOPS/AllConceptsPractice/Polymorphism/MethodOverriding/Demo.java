package OOPS.AllConceptsPractice.Polymorphism.MethodOverriding;   //runtime or dynamic

class A{
    public void show(){
        System.out.println("i A Show");
    }
}
class B extends A{
    public void show(){
        System.out.println("in B show");
    }
}
class Demo{
    public static void main(String[] args) {
        B b = new B();
        b.show();
    }
}
