import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;

public class list2 {
    public static void main(String[] args){
        List<String> l=new LinkedList<>();
        l.add("krishna");
        l.add("ravi");
        l.add("chandu");
        System.out.println(l);
        l.add(2,"shankar");
        System.out.println(l);
        System.out.println(l.lastIndexOf("moni"));
        System.out.println(l.getFirst());
        System.out.println(l.getLast());
        System.out.println(l.contains("nikhi"));
        System.out.println(l.remove("ravi"));
        System.out.println(l.size());
        System.out.println(l.add("palli"));
        System.out.println(l.add("hanuman"));
    }
}


