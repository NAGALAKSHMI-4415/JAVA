abstract class demo
{
    abstract void java();
    abstract void display();
    void js()
    {
        System.out.println("hello js");
    }
}
class monika1 extends demo
{
    public void java()
    {
        System.out.println("hello java");
    }
    public void display()
    {
        System.out.println("hello react");
    }
}

public class Abstract1 {
    public static void main(String[] args) {
        monika1 m=new monika1();
        m.java();
        m.display();
        m.js();

    }
}