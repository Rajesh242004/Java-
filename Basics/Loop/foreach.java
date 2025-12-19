package Basics.Loop;    //for each(type variable name:arrayname)

public class foreach {
    
    public static void main(String[] args) {
        String cars[] = {"bmw","audi","benz","bugatti"};
        for(String s:cars){
            System.out.println(s);
        }

        int numbers[] = {1,2,3,4,5,6,7,8,9,10};
        for(int num:numbers){
            System.out.println(num);
        }
    }
}
