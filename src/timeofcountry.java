import java.time.*;
import java.time.ZoneId;
import java.time.LocalTime;

public class timeofcountry {
    public static void main(String[] args){

        LocalTime obj1 = LocalTime.now(ZoneId.of("America/Cuiaba"));
        System.out.println(obj1);

        for(String i : ZoneId.getAvailableZoneIds())
        {
            System.out.println(i);
        }
    }
}