class x
{
    String ram;
    String rom;
    String model;
    String mname;
    public void parent(String ram,String rom,String model,String mname)
    {
        System.out.println("parent mobile configure: "+" "+ram+" "+rom+" "+model+" "+mname);
    }
}
class y extends x
{
    String ram;
    String rom;
    String model;
    String mname;
    public void parent(String ram,String rom,String model,String mname)
    {
        System.out.println("child mobile configure: "+" "+ram+" "+rom+" "+model+" "+mname);
    }
}


public class MethodOverriding4  {
    public static void main(String[] args) {
        y yy=new y();
        yy.parent("64gb","12gb","macos","iphone");

    }
}