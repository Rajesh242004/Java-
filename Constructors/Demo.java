package Constructors;

class Employee{
    private String name;
    private int salary;

    public Employee(String name,int salary){
        this.salary = salary;
        this.name = name;
    }

    public String getName(){
        return name;
    }

    public int getSalary(){
        return salary;
    }
}
public class Demo {

    public static void main(String[] args) {
        
        Employee employee = new Employee("Rajesh", 50000);
       System.out.println(employee.getName()); 
        System.out.println(employee.getSalary());

    }
    
}
