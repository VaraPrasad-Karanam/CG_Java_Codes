package Packages;
import java.text.DateFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.Date;
public class DateEx {
    public static void main(String[] args) throws ParseException {
        //Date d = new Date();
        //System.out.println(d);

        // DateFormat df1 = DateFormat.getDateInstance(DateFormat.SHORT);
        // DateFormat df2 = DateFormat.getDateInstance(DateFormat.MEDIUM);
        // DateFormat df3 = DateFormat.getDateInstance(DateFormat.LONG);
        // DateFormat df4 = DateFormat.getDateInstance(DateFormat.FULL);

        // System.out.println(df3.format(d));

        //yy --> last two digits in a year
        //yyyy --> 4 digits of year.
        //MM --> month numbers.
        //MMM --> shortcut of month name.
        //MMMM --> full month name.
        //dd --> day number.
        //HH --> hour 24h
        //hh --> hour 12h
        //mm --> minutes.
        //ss --> seconds.
        //a --> AM / PM
        //EEEE --> full day name.
        //SimpleDateFormat sdf = new SimpleDateFormat("yyyy/MM/dd"); 
        // SimpleDateFormat sdf = new SimpleDateFormat("HH.mm.ss a"); 
        // System.out.println(sdf.format(d));

        // String date = "02-12-2026";
        // SimpleDateFormat sdf = new SimpleDateFormat("dd-MM-yyyy");
        // Date d = sdf.parse(date);
        // System.out.println(d);

        LocalTime lt = LocalTime.now();
        System.out.println(lt.getSecond());
        LocalTime lt1 = LocalTime.of(23, 45);
        System.out.println(lt1);
        LocalDate ld = LocalDate.now();
        System.out.println(ld.getDayOfYear());
    }
}
