interface parent11
{
    void parentdemo(String color);
}
interface parent2
{
    void childdemo (float height);
}
class child11 implements parent1,parent2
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
public class Interface4
{
    public static void main(String[]args){
        child11 g=new child11();
        g.parentdemo("white");
        g.childdemo(5.5f);
    }
}
