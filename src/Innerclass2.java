class outer1
{
    private class innerss
    {
        void demo()
        {
            System.out.println("Inner class");
        }
    }


    void fullstack()
    {
        innerss i=new innerss();
        i.demo();
    }
}
public class Innerclass2{
    public static void main (String []args){
        outer1 o=new outer1();
        o.fullstack();
    }
}




