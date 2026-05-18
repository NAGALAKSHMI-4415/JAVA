class moverriding
{
    public void moni()
    {
        System.out.println("parent mobile");
    }
}
class child extends moverriding
{
    public void moni()
    {
        System.out.println("child mobile");
    }
}

public class MethodOverriding1{
    public static void main(String[] args) {
        child obj=new child();
        obj.moni();
    }
}