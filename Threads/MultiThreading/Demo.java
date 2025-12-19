package Threads.MultiThreading;

class Task1 extends Thread{
    public void run(){
        for(int i=1;i<=5;i++){
            System.out.println("Task1: "+i);
        }
    }
}
class Task2 implements Runnable{
    public void run(){
        for(int i=1;i<=5;i++){
            System.out.println("Task2: "+i);
        }
    }
}
class Demo{
    public static void main(String[] args) throws InterruptedException{
        Task1 task1 = new Task1();
        Task2 task2 = new Task2();
        Thread thread = new Thread(task2);

        task1.start();
        task1.join();
      
        thread.start();
        //thread.join();
    }
}
