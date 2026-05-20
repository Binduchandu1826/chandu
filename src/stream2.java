import java.util.Arrays;
import java.util.List;
import java.util.stream.Stream;

public class stream2 {
    public static void main(String[] args){
        List<Integer> l = Arrays.asList(5, 6, 7, 8, 9, 90,4);
        Stream<Integer> s1=l.stream();
        //s1.filter(i ->i%2==0)
          //.forEach(System.out::println);
        Stream<Integer> s2=s1.filter(i->i%2==0);
        s2.forEach(System.out::println);
    }
}
