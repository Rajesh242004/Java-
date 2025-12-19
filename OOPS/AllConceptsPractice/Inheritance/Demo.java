package OOPS.AllConceptsPractice.Inheritance;

class Calculator{
    public int add(int a,int b){
        return a+b;
    }
}
class SciCalculator extends Calculator{
    public int sub(int a,int b){
        return a-b;
    }
}
class Demo{
    public static void main(String[] args) {
        SciCalculator sciCalculator = new SciCalculator();
        sciCalculator.add(1,2);
        sciCalculator.sub(5, 4);
    }
}
