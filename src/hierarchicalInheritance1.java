class a
{
    public void java()
    {
        System.out.println("parent data");
    }
}
class b extends a
{
    public void nagu ()
    {
        System.out.println("child1 data");
    }
}
class c extends a
{
    public void moni ()
    {
        System.out.println("child2 data");
    }

}
public class hierarchicalInheritance1 {
    public static void main(String[] args){
        b obj=new b();
        obj.nagu();
        obj.nagu();
        c obj2=new c();
        obj2.moni();
    }
}
