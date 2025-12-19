package OOPS.Polymorphism.Static;  //method overloading

class Methods{
    public void add(int a){
        a+=10;
        System.out.println(a);
    }
    public double add(int a,int b,int c)
    {
        return a+b+c;
    } 
    public int add(int a, int b){
        return a+b;
    }
}
public class Demo{
    public static void main(String[] args) {
        Methods ME = new Methods();
        ME.add(10);
        System.out.println(ME.add(10,20,30));
        System.out.println(ME.add(2,3));
    }
}
