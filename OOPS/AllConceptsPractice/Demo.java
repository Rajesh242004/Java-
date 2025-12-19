package OOPS.AllConceptsPractice;

class Calculator{
    public int add(int a,int b){
        return a+b;
    }

    public int sub(int a,int b){
        return a-b;
    }
}
class Demo{
    public static void main(String args[]){
        Calculator calculator = new Calculator();
        int r1=10;
        int r2=20;

        int result = calculator.add(r1, r2);
        System.out.println(result);
    }
}
