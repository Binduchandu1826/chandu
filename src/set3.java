import java.util.LinkedHashSet;


public class set3 {
    public static void main(String[] args){
        LinkedHashSet<Integer> lh=new LinkedHashSet<>();
        lh.add(78);
        lh.add(20);
        lh.add(60);
        lh.add(10);
        System.out.println(lh);
        System.out.println(lh.size());
        System.out.println(lh.contains(80));
        System.out.println(lh.remove(70));
        lh.add(50);
        System.out.println(lh);
        System.out.println(lh.isEmpty());
        lh.clear();
        System.out.println(lh);

    }
}
