interface i
{
    default void java()
    {
        System.out.println("demo");
    }
}

class j implements i
{
}

public class java8
{
    static void python()
    {
        System.out.println("python");
    }

    public static void main(String[] args)
    {
        j obj = new j();
        obj.java();

        python();
    }
}