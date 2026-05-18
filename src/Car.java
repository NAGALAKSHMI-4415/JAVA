import java.util.Scanner;

class moni
{
    int speed=50;//instance varaible
    public void carspeed(int m)//local varaible(belongs to particular method only)
    {
        speed=speed+m;
        System.out.println("speed of car is "+speed+" "+"km/h");
    }
}
public class Car {
    public static void main(String[] args) {
        Scanner obj= new Scanner(System.in);
        System.out.println("Increase the accelator");
        int n= obj.nextInt();
        moni obj1=new moni();
        obj1.carspeed(n);

    }
}