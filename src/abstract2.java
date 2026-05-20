 abstract class learning {
     abstract void message(String m);
     void success() {
         System.out.println("data is successfully insert");
     }
 }
  class ravi extends learning{
      public void message(String m){
          System.out.println(m+ " message sent");
         }
     }
     public class abstract2 {
    public static void main(String[] args){
     ravi obj=new ravi();
     obj.message("hi");
     obj.success();
    }
}
