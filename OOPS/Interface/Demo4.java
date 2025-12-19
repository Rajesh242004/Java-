package OOPS.Interface;

interface Flyable{
    void fly();
}
class Bird implements Flyable{
    @Override
    public void fly(){
        System.out.println("Bird is flying");
    }
    public void flying(){
        System.out.println("bird and airplane are similar in flying");
    }
}
class Airplane extends Bird{
    @Override
    public void fly(){
        System.out.println("airplane is flying");
    }

}
class Demo4{
    public static void main(String[] args) {
        Flyable fy = new Bird();
        Airplane air = new Airplane();
        air.fly();
        air.flying();
        fy.fly();
       

    }
}
