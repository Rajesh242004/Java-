package Interfaces;
interface Computer{
    void code();
}
class Laptop implements Computer{
    public void code(){
        System.out.println("coding");
    }
}
class Desktop implements Computer{
    public void code(){
        System.out.println("fast coding");
    }
}
class Developer{
    public void devApp(Computer device){
        device.code();

    }
}
class Code2{
    public static void main(String[] args) {
        Computer lap = new Laptop();
        Computer desk = new Desktop();
        Developer rajesh = new Developer();
        rajesh.devApp(lap);
        rajesh.devApp(desk);
    }
}