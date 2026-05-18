class cars
{
    public void nexon(String colour,String regno)
    {
        System.out.println(colour+" "+regno);
    }
    public void citroen(String colour,String fueltype)
    {
        System.out.println(colour+" "+fueltype);
    }
}

public class Method2 {
    public static void main(String[] args) {
        cars obj=new cars();
        obj.nexon("blue","ka5678");
        obj.citroen("black","disel");
    }
}