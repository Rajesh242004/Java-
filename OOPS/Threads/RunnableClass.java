package OOPS.Threads;     //whenever we use the runnable interface we need to create the object for the thread and wrap the task inside the thread class 
//runnable only knows the run() method that is the job only the thread knows the start() method to do the job

class A implements Runnable{
    public void run(){
        System.out.println("Strat the engine....");
    }
}

public class RunnableClass {
    public static void main(String[] args) {
        A task = new A();
        Thread th = new Thread(task);
        th.start();
    }
}
