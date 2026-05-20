import java.util.Stack;
import java.util.LinkedList;
import java.util.List;


public class list4 {
    public static void main(String[] args) {
        List<Float> s = new Stack<>();
        s.add(40.8f);
        s.add(90.6f);
        s.add(36.f);
        System.out.println(s);
        s.addFirst(20.5f);
        System.out.println(s);
        s.addLast(60.3f);
        System.out.println(s);
        s.add(4,87.0f);
        System.out.println(s);
        s.remove(4);
        System.out.println(s);
        s.indexOf(3);
        System.out.println(s);
        System.out.println( s.size());



    }
}
