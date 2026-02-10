package student;
import java.sql.Date;

public class PartTimeStudent extends StudentDetails {
    private int hours;
    private static  final double rateperhr=500;
    public PartTimeStudent(String fn,String ln,String email,int hours,Date doj)
    {
        super(fn,ln,email,"Part Time",doj);
        this.hours=hours;
    }
    @Override
    public double calculateFees()
    {
        return hours*rateperhr;
    }
    public int getHours()
    {
        return hours;
    }
}
