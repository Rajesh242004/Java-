package OOPS.ObectsAndClasses;
import java.util.*;

class Employee{
    int id;
    String name;
    int salary;
    Scanner sc;

    public void getdata(){
         sc = new Scanner(System.in);
        System.out.println("enter the id");
        id=sc.nextInt();
        System.out.println("entr the name");
        name=sc.next();
        System.out.println("enter the salary");
        salary=sc.nextInt();
     }

     public void display(){
        System.out.println("the employee id is:"+id);
        System.out.println("the employee name is:"+name);
        System.out.println("the "+name+"is "+salary);
     }
    
     
}

class Demo{
    

    public static void main(String[] args) {
        Employee e[] = new Employee[4];
        for(int i=0;i<e.length;i++){
            e[i]=new Employee();
            e[i].getdata();

        }
         for(int i=0;i<e.length;i++){
            
            e[i].display();

        }
        
        
    }
}