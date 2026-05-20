import java.util.TreeSet;

public class set2 {
    public static void main(String[] args){
        TreeSet<Integer> t=new TreeSet<>();
        t.add(20);
        t.add(30);
        t.add(80);
        t.add(70);
        System.out.println(t);
        System.out.println(t.size());
        System.out.println(t.contains(80));
        System.out.println(t.remove(70));
        t.add(50);
        System.out.println(t);
        System.out.println(t.isEmpty());
        System.out.println(t.last());
        System.out.println(t.first());
        System.out.println(t.higher(60));
        System.out.println(t.lower(30));
        System.out.println(t.floor(50));
        System.out.println(t.ceiling(20));
        System.out.println(t.descendingSet());
        t.clear();
        System.out.println(t);

    }
}
