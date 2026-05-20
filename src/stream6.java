import java.util.Arrays;
import java.util.List;

public class stream6 {
    public static void main(String[] args) {
        List<Integer> l = Arrays.asList(5, 6, 7, 8, 9, 90, 4);

        int r = l.stream().filter(i -> i % 2 == 0).map(i -> i * 2)
                .reduce(0, (i, j) -> i + j);

        System.out.println(r);
    }
}
