import java.util.List;
import java.util.Arrays;
import java.util.function.Consumer;

class demo1 implements Consumer<Integer>
{
    @Override
    public void accept(Integer i)
    {
        System.out.println(i);
    }
}

public class foreach2java8 {
    public static void main(String[] args){
        List<Integer> l= Arrays.asList(1,4,6,3,2);
        Consumer<Integer>obj=new demo1();
        //l.foreach(i-> Systemout.println(i);
        l.forEach(obj);
    }
}
