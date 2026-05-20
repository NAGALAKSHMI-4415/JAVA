import java.util.List;
import java.util.Arrays;
import java.util.stream.Stream;


public class Stream2java8 {
    public static void main(String[] args) {
        List<String> data= Arrays.asList("Nagu","Ruchi","Moni","Deeksha","Charvi");
        Stream<String> s1 = data.stream().filter(name->name.startsWith("N")).map(name->name.toUpperCase());
        s1.forEach(System.out::println);
    }
}