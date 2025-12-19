package Constructors;
class Student{
    String name;
    int age;

    public Student(){
        System.out.println("This is student constructor");
    }

    public Student(String name){
        this.name = name;
        System.out.println("Student name is :"+name);
    }

    public Student(String name,int age){
        this.age = age;
        this.name= name;
        System.out.println("Student name is "+name+" and the student age is "+age);
    }

}
public class Demo2 {

    public static void main(String[] args) {
        
         new Student();
        new Student("Rajesh");
        new Student("rajesh ",21);
    }
    
}
