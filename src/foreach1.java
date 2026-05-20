import java.util.Arrays;
import java.util.List;

public class foreach1 {
    public static void main(String[] args){
        List<Integer> obj=Arrays.asList(5,6,7,8,9,90);
        //System.out.println(obj);

        //for(int i=0;i<5;i++){
           // System.out.println(obj.get(i));}

        obj.forEach(i->System.out.println(i));
        //foreach method reduce the code by using -> expression
        //consumer is functional interface,it can have  default method that is 'accept'
        }
}
