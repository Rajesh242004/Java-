package JavaMethods.StaticMethods;

class Main{
    static void show(String name ,double number){
        System.out.println("The programming language is: "+name+" and the version is "+number);
    } 
}
class Demo2{
    public static void main(String[] args) {
        Main.show("java",21.1);
    }
}