class university
{
    String uname;
    university(String uname)
    {
        this.uname=uname;
    }
    public void udetails()
    {
        System.out.println(uname);
    }
}
class college1 extends university
{
    String cname;
    String caddress;
    college1(String cname,String caddress,String uname)
    {
        super(uname);
        this.cname=cname;
        this.caddress=caddress;
    }
    public void c1details()
    {
        System.out.println(cname+" "+caddress+" "+uname);
    }
}
class college2 extends university
{
    String cname;
    int no_of_departments;
    college2(String cname,int no_of_departments,String uname)
    {
        super(uname);
        this.cname=cname;
        this.no_of_departments=no_of_departments;
    }
    public void c2details()
    {
        System.out.println(cname+" "+no_of_departments+" "+uname);
    }
}
class college3 extends university
{
    String cname;
    int no_of_students;
    college3(String cname,int no_of_students,String uname)
    {
        super(uname);
        this.cname=cname;
        this.no_of_students=no_of_students;
    }
    public void c3details()
    {
        System.out.println(cname+" "+no_of_students+" "+uname);
    }
}

public class hierarchicalInher5  {
    public static void main(String[] args) {
        college1 cc=new college1("Nagalakshmi","Bagalur","cmr university");
        cc.c1details();
        college2 ccc=new college2("Hema",4,"KNS");
        ccc.c2details();
        college3 cccc=new college3("Charvi",200,"UVCE");
        cccc.c3details();

    }
}
