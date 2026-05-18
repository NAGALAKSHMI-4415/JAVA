class dogs
{
    String name;
    String colour;
    String bread;
    int age;

    dogs(String name,String colour,String bread,int age)
    {
        this.name=name;
        this.colour=colour;
        this.bread=bread;
        this.age=age;

    }
    public void dog()
    {
        System.out.println(name+" "+colour+" "+bread+" "+age);
    }
}

public class Constructors3 {
    public static void main(String[] args) {
        dogs obj=new dogs("happy","white","lab",2);
        obj.dog();
    }
}