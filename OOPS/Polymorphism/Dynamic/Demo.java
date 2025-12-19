package OOPS.Polymorphism.Dynamic; //method overriding

class A{
    public void show(){
        System.out.println("in A show");
    }
}
class B extends A{
    public void show(){
        super.show(); // to use the previous class methods 
        System.out.println("in B show");
    }
}
class Demo{
    public static void main(String[] args) {
        A a = new B();
        a.show();
    }
}