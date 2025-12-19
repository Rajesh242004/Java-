package Encapsulation;

import java.util.*;
class Employee{
    private String empName;
    private int salary;

    public void setEmpName(String empname){
        this.empName=empname;
    }

    public void setSalary(int salary){
        this.salary=salary;
    }

    public String getEmpName(){
        return empName;
    }

    public int getSalary(){
        return salary;
    }
}
class Demo{
    public static void main(String[] args) {
       Scanner sc = new Scanner(System.in);
       Employee employee = new Employee();
       
       System.out.println("Enter employee name: ");
       String empName = sc.nextLine();

       System.out.println("Enter "+empName+" salary: ");
       int salary = sc.nextInt();

       employee.setEmpName(empName);
       employee.setSalary(salary);

       System.out.println("Name of the employee is: "+employee.getEmpName());
       System.out.println("Salary of the employee is: "+employee.getSalary());

       sc.close();

    }
}