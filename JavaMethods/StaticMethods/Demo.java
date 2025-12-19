package JavaMethods.StaticMethods;
class Main{
    static void show(){
        System.out.println("in static show");
    }
}
class Demo{
    public static void main(String[] args) {
        Main.show();
    }
}