import java.util.ArrayDeque;

public class dequeue {
    public static void main(String[] args){
        ArrayDeque<Integer> d=new ArrayDeque<>();
        d.push(90);
        d.push(50);
        d.push(40);
        d.push(70);
        System.out.println(d);
        d.pop();
        System.out.println(d);
        d.offer(89);
        System.out.println(d);
        d.poll();
        System.out.println(d);
        System.out.println(d.contains(20));
        System.out.println(d.size());
        System.out.println(d.getFirst());
        System.out.println(d.getLast());
        System.out.println(d.isEmpty());
        d.peek();
        System.out.println(d);
        d.offerFirst(210);
        System.out.println(d);
        d.offerLast(400);
        System.out.println(d);
        d.clear();
        System.out.println(d);





    }


}