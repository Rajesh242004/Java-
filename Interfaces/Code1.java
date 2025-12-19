package Interfaces;
interface A{                //By defaylt every methods are public and abstract
    int age = 18;
    String name = "java";    //every variables are static and final so we cannot change the value

    void show();
    void run();
}
interface X{
    void sleep();
}
interface Y extends X{

}
class B implements A,Y{
    public void show(){
        System.out.println("in show");
    }
    public void run(){
        System.out.println("running");
    }
    public void sleep(){
        System.out.println("sleeping");
    }
}
class Code1{
    public static void main (String args[]){
        A obj = new B();
        obj.show();
        obj.run();
       // A.name = "C#";
        //System.out.println(A.name);
        Y obj1 = new B();
        obj1.sleep();
    }
}