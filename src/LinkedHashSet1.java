import java.util.LinkedHashSet;

public class LinkedHashSet1 {
    public static void main(String[] args){
        LinkedHashSet<Integer> l=new LinkedHashSet<>();
        l.add(10);
        l.add(20);
        l.add(3);
        l.add(40);
        System.out.println(l);
        l.getFirst();
        System.out.println(l);
        l.getLast();
        l.remove(6);
        System.out.println(l.isEmpty());
        System.out.println(l.size());


    }

}
