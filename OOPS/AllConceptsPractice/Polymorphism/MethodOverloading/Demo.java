package OOPS.AllConceptsPractice.Polymorphism.MethodOverloading; //compile time or static

class Calculator{
    public int add(int a,int b){
        return a+b;
    }
    public double add(double a,double b){
        return a+b;
    }
}
class Demo{
    public static void main(String[] args) {
        Calculator calculator = new Calculator();
        calculator.add(2.1, 2.3);
        calculator.add(2,1);

        

        System.out.println();
    }
}

