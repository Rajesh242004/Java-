//Abstract and Anoymous inner class 
package Innerclass;
 abstract class A{
    public abstract void show();
 }
 class Code3{
    public static void main(String args[]){
        A obj = new A(){
            public void show(){
                System.out.println("in SHow");
            }
        };
        obj.show();             // For abstract class instead of creating another class and extending to that we can simply create the anonymous inner class for the abstract class
        //we are not creating the object of A we are creating the object of inner class
    }
 }