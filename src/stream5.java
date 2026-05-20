import java.util.Arrays;
import java.util.List;
import java.util.function.BinaryOperator;
import java.util.stream.Stream;


public class stream5 {
    public static void main(String[] args) {
        List<Integer> l = Arrays.asList(5, 6, 7, 8, 9, 90, 4);
        Stream<Integer> s1 = l.stream();
        Stream<Integer> s2 = s1.filter(i -> i % 2 == 0);
        Stream<Integer> s3 = s2.map(i -> i * 2);
        BinaryOperator<Integer> b = new BinaryOperator<Integer>() {
            @Override
            public Integer apply(Integer i, Integer j) {
                return i+j;
            }
        };
        int r = s3.reduce(0, b);
        System.out.println(r);
    }
}
