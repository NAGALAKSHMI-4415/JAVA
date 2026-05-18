
class maths
{
    public void area(int side)
    {
        System.out.println("area of square"+" "+side*side);
    }
    public void area(int l,int b)
    {
        System.out.println("area of rectangle"+" "+l*b);
    }
    public void area(double r)
    {
        System.out.println("area of circle"+" "+3.14*r*r);
    }
}


public class MethodOverloading {
    public static void main(String[] args) {
        maths mm=new maths();
        mm.area(3);
        mm.area(8,9);
        mm.area(7.1);
    }
}