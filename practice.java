class Human{
    private int age;
    private String name;

    public Human(){
        age = 12;
         name = "john";
    }

    public Human(int age,String name){
        this.age=age;
        this.name=name;
    }

    public int getage(){
        return age;
    }
    public String getname(){
        return name;
    }
}class practice{
    public static void main(String args[]){

        Human obj = new Human();
        Human obj1 = new Human(15,"java");
        System.out.println(obj.getage() + ":" + obj.getname());
        System.out.println(obj1.getname() + ":" + obj1.getname());
    }
}