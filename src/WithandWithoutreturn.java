class abc
{
    public void add(int a,int b)
    {
        System.out.println("addition"+" "+(a+b));
    }
    public int sub(int a,int b)
    {
        return a-b;
    }
    public void mul(int a,int b)
    {
        System.out.println("multiplication"+" "+(a*b));
    }
    public int div(int a,int b)
    {
        return a/b;
    }

}

public class WithandWithoutreturn {
    public static void main(String[] args) {
        abc obj=new abc();
        obj.add(5,1);
        obj.mul(6,8);
        int r=obj.sub(9,3);
        System.out.println("Division is:"+" "+obj.div(8,5));
        System.out.println("subtraction"+" "+r);

    }
}