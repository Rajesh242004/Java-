package OOPS.Constructor;
class Bank{
    int accno;
    String bankname;

    public Bank(int accno,String bankname){
        this.accno=accno;
        this.bankname=bankname;
        
    }
}
class Demo{
    public static void main(String[] args) {
        Bank obj = new Bank(543,"central bank");
        System.out.println(obj.accno+" "+obj.bankname);
    }
} 