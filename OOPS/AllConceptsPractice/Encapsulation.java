package OOPS.AllConceptsPractice;

class Bank{
    private long accNo;
    private String userName;

    public Bank(long accNo,String userName){
        this.accNo = accNo;
        this.userName=userName;
    }

    // public void setAccNo(long accNo){
    //     this.accNo = accNo;
    // }

    public long getAccNo(){
        return accNo;
    }

    // public void setUserName(String userName){
    //     this.userName = userName;
    // }

    public String getUserName(){
        return userName;
    }
}
class Encapsulation{
    public static void main(String[] args) {
        Bank bank = new Bank(23424875l,"rajesh");
        // bank.setAccNo(876657565l);
        // bank.setUserName("Rajesh");

        System.out.println(bank.getAccNo()+" "+bank.getUserName());
    }
}