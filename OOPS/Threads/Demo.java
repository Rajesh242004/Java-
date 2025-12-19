package OOPS.Threads;

public class Demo {
    public static void main(String[] args) {
        Thread T = Thread.currentThread();
        System.out.println(" the thread is :"+T);
        T.setName("JavaThreads");
        System.out.println("Name changed :"+T);

        try{
            for(int i=0;i<5;i++){
                System.out.println("Value is :"+i);
                T.sleep(1000);
            }
        }catch(InterruptedException e){
            System.out.println("Thread was interrupted!");
        }
         System.out.println("Main thread execution finished.");
    }
}
