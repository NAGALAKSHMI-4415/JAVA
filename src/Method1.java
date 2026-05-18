class monika
{
    String name="nagu";
    int age=22;
    public void person()
    {
        System.out.println("Em chestunav nagu");
    }
    public void animal()
    {
        System.out.println("Tinnava nagu");
    }
    public int java(int a)
    {
        return a;
    }
}


public class Method1 {
    public static void main(String[] args) {
        monika obj=new monika();
        monika obj1=new monika();
        System.out.println(obj.name+" "+obj1.age);
        System.out.println(obj.java(4 ));
        obj.person();
        obj.animal();

    }
}