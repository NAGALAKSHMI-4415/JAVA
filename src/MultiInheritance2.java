class vehicle
{
    String no_of_wheels;
    String fueltype;
    vehicle(String no_of_wheels,String fueltype)
    {
        this.no_of_wheels=no_of_wheels;
        this.fueltype=fueltype;
    }
    public void vehicledetails()
    {
        System.out.println(no_of_wheels+" "+fueltype);
    }
}
class bike extends vehicle
{
    String colour;
    String regno;
    bike(String colour,String regno,String no_of_wheels,String fueltype )
    {
        super(fueltype,no_of_wheels);
        this.colour=colour;
        this.regno=regno;


    }
    public void bikedetails()
    {
        System.out.println(no_of_wheels+" "+colour+" "+regno+" "+fueltype);
    }
}
class rider extends bike
{
    int price;
    rider(String colour,String regno,String no_of_wheels,String fueltype,int price)
    {
        super(no_of_wheels,fueltype,colour,regno);
        this.price=price;
    }
    public void riderdetails()
    {
        System.out.println(no_of_wheels+" "+colour+" "+regno+" "+fueltype+" "+price);
    }
}

public class MultiInheritance2 {
    public static void main(String[] args) {
        rider r=new rider("black","ka7896i","4w","diesel",900000);
        r.riderdetails();
    }
}

