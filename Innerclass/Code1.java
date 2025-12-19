package Innerclass;
class A{
    public void show(){
        System.out.println("in a show");
    }
    static class B{
        public void config(){
            System.out.println("in b show");
             
        }
    }
}
class Code1{
    public static void main(String[] args) {
        A obj = new A();
        obj.show();

       // A.B obj1 = obj.new B();       //to create the object of the inner class B
        //obj1.config();

        A.B obj1 = new A.B();         //to crate the object of the static inner class
        obj1.config();
    }
}