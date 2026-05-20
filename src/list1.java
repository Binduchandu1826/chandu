import java.util.ArrayList;
import java.util.List;
public class list1 {
    public static void main(String[] args){
        List<Integer> l=new ArrayList<>();
        l.add(40);
        l.add(90);
        l.add(36);
        System.out.println(l);
        l.addFirst(20);
        System.out.println(l);
        l.addLast(60);
        System.out.println(l);
        l.add(4,87);
        System.out.println(l);
        l.remove(4);
        System.out.println(l);
        l.indexOf(3);
        System.out.println(l);
        System.out.println( l.size());
        System.out.println(l.set(2,13));
        System.out.println(l.contains(70));
        System.out.println(l.isEmpty());
        System.out.println(l.reversed());
        System.out.println(l.getFirst());
        System.out.println(l.getLast());







    }

}
