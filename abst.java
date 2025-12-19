abstract class Car{
    public abstract void drive();
    public abstract void direction();

    public void playmusic(){
        System.out.println("music palyin");
    }
}
abstract class BMW extends Car{
    public void drive(){
        System.out.println("driving");
    }
}
class UpdatedBMW extends BMW{
    public void direction(){
        System.out.println("show direction");
    }

}
class abst{
    public static void main(String args[]){
        Car obj = new UpdatedBMW();
        obj.playmusic();
        obj.drive();
        obj.direction();
    }
}