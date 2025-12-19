//Anoynous inner class 
package Innerclass;
class A{
    public void show(){
        System.out.println("in a show");
    }
}
class Code2{
    public static void main(String args[]){
        A obj = new A(){
            public void show(){
                System.out.println("in new A show");
            }
        };
        obj.show();
    }
}