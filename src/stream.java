import java.util.Arrays;
import java.util.List;
import java.util.stream.Stream;

public class stream {
    public static void main(String[] args){
        List<String> names= Arrays.asList("ROSE","roopa","chandu","vini");
        Stream<String> s=names.stream();
        Stream<String> ss=s.filter(name->name.startsWith("r"));
        Stream<String> m=ss.map(name->name.toUpperCase());
         m.forEach(System.out::println);
    }
}
