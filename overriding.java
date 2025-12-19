class A{
    public void show(){
        System.out.println("in A show");
    }

}
class B extends A{
    public void show(){
        System.out.println("in b show");
    }
}
class overriding{
    public static void main(String args[]){

        B obj = new B();
        obj.show();
    }
}