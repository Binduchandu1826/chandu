import java.util.Arrays;
import java.util.List;
import java.util.function.Consumer;

class krishna implements Consumer<Integer>{
    @Override
    public void accept(Integer i) {
        System.out.println(i);
    }
}


 public class fuctionalInterface1 {
     public static void main(String[] args) {
         List<Integer> l = Arrays.asList(5, 6, 7, 8, 9, 90);
         Consumer<Integer> obj = new krishna();
         l.forEach(obj);

     }
 }
