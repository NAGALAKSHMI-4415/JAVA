class abcdef
{
    String name;
    int age;
    abcdef(String name,int age)
    {
        this.name=name;
        this.age=age;
    }
    public void java()
    {
        System.out.println(name+" "+age);
    }

}


public class Constructors2 {
    public static void main(String[] args) {
        abcdef obj=new abcdef("nagu",23);
        obj.java();

    }
}