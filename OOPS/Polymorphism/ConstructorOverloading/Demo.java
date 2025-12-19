package OOPS.Polymorphism.ConstructorOverloading;

class Constructor{
    public Constructor(){
        this(10,20);
        System.out.println("default");
    }
    public Constructor(int a,int b){
        this(1,2,3);
        System.out.println("two parameterised "+a+b);
     }
     public Constructor(int a,int b,int c){
        System.out.println(a+b+c);
     }
}
class Demo{
    public static void main(String[] args) {
       @SuppressWarnings("unused")
        Constructor cs = new Constructor();
    }
}
