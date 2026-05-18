interface i1
{
    void demo();
}
public class lamdaexpressionjava8 {
    public static void main(String[] args) {
        i1 obj=() -> System.out.println("developers");

        obj.demo();

    }
}