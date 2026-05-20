import java.util.Arrays;
import java.util.List;
import java.util.stream.Stream;

public class stream1 {
    public static void main(String[] args)
    {
        List<Integer> l = Arrays.asList(5, 6, 7, 8, 9, 90);
        Stream<Integer> s1=l.stream();
        s1.forEach(System.out::println);
        /*
        stream is a interface and method also,that we can't reuse it again
        method is used are filter for divide-predicate
                            map for modify-appy
                            reduce for combine-boolean
        :: is a method references
         */

    }
}
