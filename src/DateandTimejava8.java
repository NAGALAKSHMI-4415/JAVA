import java.time.LocalDate;
import java.time.LocalTime;
import java.time.ZoneId;

public class DateandTimejava8 {
    public static void main(String[] args){
        LocalDate obj= LocalDate.of(2003,10,10);
        LocalDate obj1= LocalDate.now();
        System.out.println(obj);
        System.out.println(obj1);
    }
}

