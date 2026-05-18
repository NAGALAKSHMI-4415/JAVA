import java.util.HashSet;
import java.util.HashSet;

public class HashSet1 {
    public static void main(String[] args){
        HashSet<Integer> h=new HashSet<>();
        h.add(10);
        h.add(20);
        h.add(3);
        h.add(5);
        System.out.println(h);
        h.size();
        System.out.println(h);
        h.clear();
        System.out.println(h);
        h.contains(9);
        System.out.println(h);
        h.isEmpty();
        System.out.println(h);
        h.toArray();
        System.out.println(h);
        h.getClass();
        System.out.println(h);
        System.out.println(h.equals(8));
        System.out.println(h.contains(2));
        System.out.println(h.isEmpty());
        System.out.println(h.remove(9));
        h.clear();

    }
}
