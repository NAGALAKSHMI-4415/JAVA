class person
{
    String name="MONIKA";
    int age=21;
}
class dog
{
    String name="happy";
    String colour="white";
    int age=2;
}
class cat
{
    String name="cutie";
    String colour="black";
    int age=6;
}

public class Createclass {
    public static void main(String[] args) {
        person obj=new person();
        person obj1=new person();
        dog obj2=new dog();
        cat obj3=new cat();
        System.out.println(obj.name+" "+obj2.age);
        System.out.println(obj2.name+" "+obj2.colour+" "+obj2.age);
        System.out.println(obj3.name+" "+obj3.colour+" "+obj3.age);
    }
}