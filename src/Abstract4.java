abstract class vehicle1
{
    abstract void start();
}
class car1 extends vehicle1
{
    public void start()
    {
        System.out.println("car in rest");
    }
}
class motorcycle extends vehicle1
{
    public void start()
    {
        System.out.println("motorcycle in rest");
    }
}

public class Abstract4 {
    public static void main(String[] args) {
        car1 c=new car1();
        c.start();
        motorcycle m=new motorcycle();
        m.start();
    }
}
