package OOPS.Collection.List;
import java.util.*;
class Student{
    private int id;
    private String name;
    private int age;

    public Student(int id,String name ,int age){
        this.id=id;
        this.name=name;
        this.age=age;
    }
    public String toString(){
        return id+""+name+""+age;
    }
   // public void display(){
     //   System.out.println(id+""+name+""+age);
    //}
}
class Demo{
    public static void main(String[] args) {
        List<Student> obj = new ArrayList<Student>();
        obj.add(new Student(101, "rajes", 22));
        obj.add(new Student(102, "rakesh", 21));

        System.out.println(obj);

        //for(Student o :obj){
          //  o.display();
        //}
    }
}