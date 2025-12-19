package OOPS.Constructor;
class Employee{
    int id;
    String name;
    int salary;

    public Employee(){
        id = 101;
        name="rajesh";
        salary = 50000;
    }

    public void display(){
        System.out.println("Employee id: "+id);
        System.out.println("Employee name: "+name);
        System.out.println(name+" salary "+" is "+salary);
    }
}
class Main{
    public static void main(String[] args) {
        Employee em  = new Employee();
        em.display();
    }
}
