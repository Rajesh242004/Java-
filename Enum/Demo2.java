package Enum;

enum Status{
    Success,Running,Pending,Failed
}
class Demo2{
    public static void main(String[] args) {
        //Status s = Status.Running;
        //System.out.println(s);
        //To print all the values
        Status[] sc = Status.values();
        for(Status s:sc ){
            System.out.println(s+":"+s.ordinal());
        }

    }
}