 abstract class PQ{
   abstract  void demo();

    }
     public class anonymous {
    public static void main(String[] args){
        PQ obj=new PQ(){
            public void demo(){    //when we need to decalre the method once
                System.out.println("java developer");
            }
        } ;
        obj.demo();
    }
}
