package Basics.Array;

public class Demo2 {
    public static void main(String[] args) {
        
    
    int ages[] = {20,16,38,43,14,36};
    int length=ages.length;
    int lowestAge = ages[0];

    for(int age:ages){
        if(age<lowestAge){
            lowestAge=age;
        }
    }System.out.println("Lowest age: "+lowestAge);
    System.out.println(length);
}
}

        

    
    

