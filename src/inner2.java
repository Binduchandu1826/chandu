class outer1{
   private  class inner {
       public void demo() {
           System.out.println("inner class");
       }
   }
    void fullstack(){
    inner i =new inner(); //this is  method is declare in outer class because inner class is private ,so can't access direct
    i.demo();
    }
}

public class inner2 {
    public static void main(String[] args) {
        outer1 o = new outer1();
        o.fullstack();
    }
}
