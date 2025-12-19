package OOPS.AllConceptsPractice.Interface;

interface A{
    void show();
}
interface B {
    int add( int a,int b);
}
interface C extends B{

}
class Calc implements C,A{
    public void show(){
        System.out.println("in cals");
    }
    public int add(int a,int b){
        return a+b;
    }
}
class Demo{
    public static void main(String[] args) {
        Calc calc = new Calc();
    }
}
