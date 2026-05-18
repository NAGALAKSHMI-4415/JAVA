class mobile
{
    int battery=370;

    public void mobiledetails( String name, String colour , String ram , String rom)
    {
        System.out.println(name+" "+colour+" "+ram+" "+rom);
    }
    public void message()
    {
        if(battery<20)
        {
            System.out.println("Low battery please charge");
        } else if (battery>=21 && battery<=60)
        {
            System.out.println("battery is perfect");
        }
        else
        {
            System.out.println("battery is full");
        }
    }
}

public class Method4 {
    public static void main(String[] args) {
        mobile mm=new mobile();
        mm.mobiledetails("iphone","green","120gb","80gb");
        mm.message();
    }
}