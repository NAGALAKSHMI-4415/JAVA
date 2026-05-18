class parent
{
    public void moni(int a,int b)
    {
        System.out.println(a+b);
    }
}
class childs extends parent
{
    public void moni(int a,int b,int c)
    {
        System.out.println(a+b*c);
    }
}

public class MethodOverriding2 {
    public static void main(String[] args) {
        childs dd=new childs();
        dd.moni(2,4,8);
    }
}