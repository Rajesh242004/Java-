package OOPS.Threads;             //Don't need to create the object for the thread class need to create the object for the class that extends the thread class
class A extends Thread{
    public void run(){
        System.out.println("Start the program...");
    }
}
class ThreadClass extends A{
    public static void main(String[] args) {
        A th = new A();
        th.start();
    }
}