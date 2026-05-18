class animals
{
    String colour;
    animals(String colour)
    {
        this.colour=colour;
    }
    public void adetails()
    {
        System.out.println(colour);
    }
}
class animals1 extends animals
{
    String name;
    int age;
    animals1(String name,int age,String colour)
    {
        super(colour);
        this.name=name;
        this.age=age;
    }
    public void a1details()
    {
        System.out.println(colour+" "+name+" "+age);
    }
}
class animals2 extends animals1
{
    String breed;
    animals2(String breed,String name,int age,String colour)
    {
        super(name,age,colour);
        this.breed=breed;
    }
    public void a2details()
    {
        System.out.println(colour+" "+name+" "+age+" "+breed);
    }
}
public class MultiInheritance3 {
    public static void main(String[] args) {
        animals2 aa=new animals2("lab","Browni",2,"Brown");
        aa.a2details();

    }
}
