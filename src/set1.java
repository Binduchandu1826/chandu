import java.util.HashSet;

public class set1 {
    public static void main(String[] args){
        HashSet<Integer> h=new HashSet<>();
        h.add(10);
        h.add(20);
        h.add(30);
        h.add(60);
        System.out.println(h);
        h.remove(10);
        System.out.println(h);
        System.out.println(h.size());
        System.out.println(h.contains(20));
        System.out.println(h.isEmpty());
        h.clear();
        System.out.println(h);








    }
}
