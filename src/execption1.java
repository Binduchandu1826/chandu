public class execption1 {
    public static void main(String[] args){
       //int a=10;
        //int b=5;//normal
        int c=20;
        int d=0;  //critical
        try{
            System.out.println(c/d);
        }
        catch (Exception e){
            System.out.println(e);
        }


    }
}
