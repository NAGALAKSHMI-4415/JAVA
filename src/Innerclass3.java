class a1
{
    void demo()
    {
        class b
        {
            void nagu()
            {
                System.out.println("method local inner class");
            }
        }
        b obj=new b();
        obj.nagu();
    }
}

public class Innerclass3 {
    public void main(String[]args)
    {
        a1 obj1=new a1();
        obj1.demo();
    }
}
