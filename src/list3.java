import java.util.Vector;
import java.util.LinkedList;
import java.util.List;

public class list3 {
    public static void main(String[] args) {
        List<String> l = new Vector<>();
        l.add("nikhi");
        l.add("ravi");
        l.add("chandu");
        System.out.println(l);
        l.add(2, "vinu");
        System.out.println(l);
        System.out.println(l.lastIndexOf("moni"));
        System.out.println(l.getFirst());
        System.out.println(l.getLast());
        System.out.println(l.contains("nikhi"));
        System.out.println(l.remove("ravi"));
        System.out.println(l.size());
        l.add("hari");
        System.out.println(l);
        l.add("radha");
        System.out.println(l);

    }
}
