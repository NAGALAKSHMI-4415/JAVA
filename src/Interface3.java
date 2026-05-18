interface parent1
{
    void parentdemo(String color);
}
interface child1 extends  parent1
{
    void childdemo (float height);
}
class grandchild implements child1
{
    public void parentdemo(String color)
    {
        System.out.println(color);
    }
    public void childdemo(float height)
    {
        System.out.println(height);
    }

}
public class Interface3
{
    public static void main(String[]args){
        grandchild g=new grandchild();
        g.parentdemo("white");
        g.childdemo(5.5f);
    }
}
