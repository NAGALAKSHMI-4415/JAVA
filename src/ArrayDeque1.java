import java.util.ArrayDeque;
import java.util.ArrayDeque;

public class ArrayDeque1 {
    public static void main(String[] args){
        ArrayDeque<Integer> p=new ArrayDeque<>();
        p.push(20);
        p.push(30);
        p.offer(10);
        System.out.println(p);
        p.pop();
        System.out.println(p);
        p.poll();
        System.out.println(p);
        p.peekFirst();
        System.out.println(p);
        p.offerFirst(50);
        System.out.println(p);
        p.offerLast(100);
        System.out.println(p);
        p.pollFirst();
        System.out.println(p);
        p.pollLast();
        System.out.println(p);
        p.add(200);
        System.out.println(p);
        //p.peek();
        System.out.println(p.peek());
        //p.peekfirst();
        System.out.println(p.peekFirst());
        //p.peeklast();
        System.out.println(p.peekLast());
        System.out.println(p.element());
        System.out.println(p.contains(9));
        System.out.println(p.size());
        System.out.println(p.isEmpty());
        System.out.println(p.iterator());
        System.out.println(p.toArray());
        System.out.println(p.isEmpty());
        System.out.println(p.remove());
    }
}

