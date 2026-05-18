class banks
{
    public double bankdetails()
    {
        return 9.5;
    }
}
class vehicleloan extends banks
{
    public double bankdetails()
    {
        return 7.5;
    }
}
class educationalloan extends banks
{
    public double bankdetails()
    {
        return 4.5;
    }
}
class personalloan extends banks
{
    public double bankdetails()
    {
        return 12.5;
    }
}


public class MethodOverriding3  {
    public static void main(String[] args) {
        vehicleloan vv=new vehicleloan();
        System.out.println("intrest of vehicalloan"+" "+vv.bankdetails());
        educationalloan ee=new educationalloan();
        System.out.println("intrest of educationalloan"+" "+ee.bankdetails());
        personalloan pp=new personalloan();
        System.out.println("intrest of personalloan"+" "+pp.bankdetails());
    }
}