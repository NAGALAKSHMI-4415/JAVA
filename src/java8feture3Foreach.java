import java.util.Arrays;
import java.util.List;

public class java8feture3Foreach {
    public static void main(String[] args) {
        List<Integer> obj = Arrays.asList(1, 3, 2, 6, 3);
        //System.out.println();
        for (int i = 0; i < 5; i++) {
            System.out.println(obj.get(i));
        }
        //for(int i:l)
        //{
        //System.out.println(l.get(i));
    }
}


