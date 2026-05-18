import java.util.List;
import java.util.Arrays;
import java.util.stream.Stream;


public class Streamjava8 {
    public static void main(String[] args) {
        List<Integer> l = Arrays.asList(1, 5, 7, 9, 2);
        Stream<Integer> s1 = l.stream();
        s1.forEach(System.out::println);
    }
}
