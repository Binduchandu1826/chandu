 abstract class vehicles{
    abstract void start();
}
class cars extends vehicles{
    public  void start(){
        System.out.println("get ready to start the car");
    }
}
 class motorcycle extends vehicles{
    public  void start(){
     System.out.println("get ready to start the motocycle");
     }
}
 public class abstract4 {
     public static void main(String[] args) {
         cars obj = new cars();
         obj.start();
         motorcycle obj1 = new motorcycle();
         obj.start();
     }
 }

