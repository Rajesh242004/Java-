package OOPS.Threads;

class NewThread2 implements Runnable{
    String name;
    Thread T;
    NewThread2(String threadname){
        name = threadname;
        T = new Thread(this , name);
        System.out.println("New Thread: "+T);
        T.start();
    }
    public void run(){
        try{
            for(int i = 5;i > 0;i--){
                System.out.println(name + ":" + i);
                Thread.sleep(1000);
            }
        }
        catch(InterruptedException e){
            System.out.println(name + "Interrupted");
        }
        System.out.println(name + "existing");
    }
}
public class MultiThreading{
    public static void main(String[] args) {
        new NewThread2("java");
        new NewThread2("python");
        new NewThread2("C#");
        try{
            Thread.sleep(10000);
        }
        catch(InterruptedException e){
            System.out.println("Main thread interrupted");
        }
        System.out.println("Main thread exiting");
    }
}
