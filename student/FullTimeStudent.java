package student;
import java.sql.Date;

public class FullTimeStudent extends StudentDetails {
    private double fees;
    public FullTimeStudent(String fn,String ln,String email,double fees,Date doj)
    {
        super(fn,ln,email,"Full Time",doj);
        this.fees=fees;
    }
    @Override
    public double calculateFees()
    {
        return fees;
    }
    public int getHours()
    {
        return 0;
    }
}
