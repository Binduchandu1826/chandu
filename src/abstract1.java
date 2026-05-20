 abstract class learn{
     abstract void node();
     abstract void react();
      void js(){
         System.out.println("hi");
     }
    }
    class chandu extends learn{
    public void node(){
        System.out.println("hello all");
    }
    public void react(){
        System.out.println("good morning");
    }
    }

    public class abstract1 {
    public static void main(String[] args){
     chandu obj=new chandu();
     obj.node();
     obj.react();
     obj.js();
    }
}
