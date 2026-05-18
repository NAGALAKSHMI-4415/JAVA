class polyy2
{
    public void ppdetails(int a,int b)
    {
        System.out.println(a+b);
    }
    public void ppdetails(int a,int b,int c)
    {
        System.out.println(a+b+c);
    }
}

public class Polymorphism2 {
    public static void main(String[] args) {
        polyy2 pp=new polyy2();
        pp.ppdetails(3,6,8);
    }
}