class outer
{
    class inners
    {
        void demo()
        {
            System.out.println("Inner class");
        }
    }
}

public class Innerclass1
{
    public static void main (String[]args)
    {
        outer o=new outer();
        outer.inners i=o.new inners();
        i.demo();
    }
}
