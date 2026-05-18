import java.util.TreeSet;
import java.util.TreeSet;

public class TreeSet1 {
    public static void main(String[] args){
        TreeSet<Integer> t=new TreeSet<>();
        t.add(20);
        t.add(30);
        t.add(4);
        t.add(60);
        System.out.println(t);
        t.remove(30);
        System.out.println(t);
        System.out.println(t.first());
        System.out.println(t.last());
        System.out.println(t.lower(20));
        System.out.println(t.higher(10));
        System.out.println(t.floor(6));
        System.out.println(t.ceiling(3));
        System.out.println(t.floor(80));
        System.out.println(t.pollFirst());
        System.out.println(t.pollLast());
        System.out.println(t.removeFirst());
        System.out.println(t.removeLast());
    }
}
