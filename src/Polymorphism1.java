class poly1
{
    String name;
    String addresss;
    public void polydetails(String name,String addresss)
    {
        System.out.println(name+" "+addresss);
    }
    public void polydetails(int age,String branch)
    {
        System.out.println(age+" "+branch);
    }
}

public class Polymorphism1 {
    public static void main(String[] args) {
        poly1 pp=new poly1();
        pp.polydetails(18,"cse");
        pp.polydetails("monika","yelanka");

    }
}