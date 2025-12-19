package Innerclass;

class A {
    public void show(){
        System.out.println("in show");
    }
}
class Code3{
    public static void main(String args[]){
        A obj = new A(){
            public void config(){
                System.out.println("in config");
            }
            public void show(){
                config();
            }

        };
        obj.show();
    }
}
