abstract class vyshu
{
    abstract void message(String m);
    void sucess()
    {
        System.out.println("data updated successfully");
    }
}
class nagu extends vyshu
{
    public void message(String m)
    {
        System.out.println(m+ " message sent");
    }
}

public class Abstract2 {
    public static void main(String[] args) {
        nagu n=new nagu();
        n.message("hi nagu andhuku class ki rale bore kodutundi");
        n.sucess();
    }
}