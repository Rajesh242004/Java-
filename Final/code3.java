package Final;
class Calc{
    public final void show(){
        System.out.println("in calculator");
    }
    public void add(int num1,int num2){
        System.out.println(num1+num2);
    }
}
class AdvCalc extends Calc{
   // public void show(){  shows error because the method is in final 
     //   System.out.println("in laptop");
    //}
    public void add(int num1,int num2){
        System.out.println(num1+num2);
    }
}
class code3{
    public static void main(String args[]){
        AdvCalc obj = new AdvCalc();
        obj.show();
        obj.add(5,5);
    }
}