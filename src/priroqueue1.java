import java.util.PriorityQueue;

public class priroqueue1 {
    public static void  main(String[] args){
        PriorityQueue<Integer> p=new PriorityQueue<>();
        p.offer(24);
        p.offer(60);
        p.offer(80);
        System.out.println(p);
        p.poll();
        System.out.println(p);
        p.peek();
        System.out.println(p);
        p.offer(90);
        p.offer(76);
        System.out.println(p);
        System.out.println(p.contains(40));
        System.out.println(p.size());
        System.out.println(p.isEmpty());
        p.add(89);
        System.out.println(p);
        p.remove(80);
        System.out.println(p);
        p.clear();
        System.out.println(p);
        p.offer(79);
        System.out.println(p);





    }
}
