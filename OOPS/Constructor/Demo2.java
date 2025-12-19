package OOPS.Constructor;
import java.util.*;
class Bank{
    private String bnkloc;
    private String bankname;                  //instance variable
    private long accno;

    public Bank(String bnkloc, String bankname,long accno ){
        this.bnkloc=bnkloc;
        this.bankname=bankname;
        this.accno=accno;
    }
    public String getbnkloc(){
        return bnkloc;
    }
    public String getbankname(){
        return bankname;
    }
    public long getaccno(){
        return accno;
    } 
}
class Demo2{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);                 //local variable
        
       System.out.println("Enter the bank location: ");
       String location = sc.nextLine();

       System.out.println("Enter the bank name: ");
       String name = sc.nextLine();
       
       System.out.println("Enter the acc number of the user: ");
       long num = sc.nextLong();

       Bank obj = new Bank(location,name,num);
       System.out.println("\nBank Details");
       System.out.println("Bank Location : "+obj.getbnkloc());
       System.out.println("Bank Name: "+obj.getbankname());
       System.out.println("User acc no: "+obj.getaccno());

       sc.close();

    }
}