abstract class A11
{
    abstract void demo();
}
public class Innerclass4{
    public static void main(String[] args) {
        A11 obj = new A11() {
            public void demo() {
                System.out.println("java developer");
            }
        };
        obj.demo();
    }
}

