package Exceptions;
class Demo{
    public static void main(String args[]){
        int i = 2;
        int j = 0;
        try{
            j=28/i;
        }
        catch(Exception e){
            System.out.println("something went wrong");
        }
        System.out.println("its all good");
    }
}