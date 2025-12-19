package Basics.Array;

public class Demo1 {
    public static void main(String[] args) {
        String cars[] = {"bmw","audi","benz"};
        cars[0]="volvo";
        //System.out.println(cars[0]);
        for(String s:cars){
            System.out.println(s);
        }
        System.out.println("The length of the array is: "+cars.length);
    }
}
