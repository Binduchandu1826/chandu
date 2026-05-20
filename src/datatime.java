import java.time.LocalDate;
import java.time.LocalTime;
import java.time.ZoneId;

public class datatime {
    public static void main(String[] arsg){

        LocalDate obj = LocalDate.now();
        System.out.println(obj);
        LocalDate obj1=LocalDate.of(2005,2,17);
        System.out.println(obj1);
        LocalTime o=LocalTime.now();
        System.out.println(o);
        System.out.println();
        LocalTime ob=LocalTime.now(ZoneId.of("Europe/Istanbul"));
        for(String i  : ZoneId.getAvailableZoneIds()){
            System.out.println(i);
        }


    }
}
