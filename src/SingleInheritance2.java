class dog2
{
    String name;
    String colour;
    dog2(String name,String colour)
    {
        this.name=name;
        this.colour=colour;
    }
    public void dogdeteails()
    {
        System.out.println(name+" "+colour);
    }
}
class babydog extends dog2
{
    String name;
    String colour;
    String breed;
    int age;
    babydog(String name,String colour,String breed,int age)
    {
        super(name,colour);
        this.breed=breed;
        this.age=age;
    }
    public void babydogdetails()
    {
        System.out.println(breed+" "+age);
    }
}

public class SingleInheritance2 {
    public static void main(String[] args) {
        babydog obj=new babydog("happy","white","lab",2);
        obj.dogdeteails();
        obj.babydogdetails();
    }
}