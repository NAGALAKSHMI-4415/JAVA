import java.util.PriorityQueue;
import java.util.PriorityQueue;

public class PriorityQueue1 {
    public static void main(String[] args) {
        PriorityQueue<Integer> p = new PriorityQueue();
        p.offer(30);
        p.offer(40);
        p.offer(2);
        System.out.println(p);
        p.poll();
        System.out.println(p);
        p.peek();
        System.out.println(p);
        p.add(20);
        System.out.println(p);
        p.clear();
        System.out.println(p);
        p.comparator();
        System.out.println(p);
        p.contains(90);
        System.out.println(p);
        p.remove(10);
        System.out.println(p);
        p.size();
        System.out.println(p);
        p.clear();
        System.out.println(p);
        System.out.println(p.isEmpty());
        System.out.println(p.element());
        System.out.println(p.parallelStream());

    }
}