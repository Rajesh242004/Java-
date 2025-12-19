package OOPS.Inheritance;

import java.util.Scanner;

 class Employee{
    int id;
    String name;
    int salary;

    public Employee(int id,String name,int salary){
        this.id = id;
        this.name = name;
        this.salary = salary;
    }

    public void display(){
        System.out.println("\nEmployee details:");
        System.out.println("Employee id is: "+id);
        System.out.println("Employee name is: "+name);
        System.out.println(name+" salary is "+salary);
    }
}
 class Manager extends Employee{
    String dept;

    public Manager(int id,String name,int salary,String dept){
        super(id,name,salary);
        this.dept = dept;

    }
    public void display(){
        super.display();
        System.out.println(name+" department is: "+dept);
    }
}
public class Demo{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter the id");
        int id = sc.nextInt();
        System.out.println("enter name");
        String name = sc.next();
        System.out.println("enter salary");
        int salary = sc.nextInt();
        System.out.println("enter dept");
        String dept = sc.next();
        Manager mn = new Manager(id,name,salary,dept);
        mn.display();
        sc.close();
    }
}