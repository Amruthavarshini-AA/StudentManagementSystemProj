package student;
import java.sql.Date;

public abstract class StudentDetails {
    
     protected int stdid;
     protected String firstname;
     protected String lastname;
     protected String email;
     protected String stdtype;
     protected Date dateofjoining;

    public StudentDetails(String firstname,String lastname ,String email,String stdtype,Date doj)
    {
             
             this.firstname=firstname;
             this.lastname=lastname;
             this.email=email;
             this.stdtype=stdtype;
             this.dateofjoining=doj;
    }
    public abstract double calculateFees();
    public String getFirstName() {
    return firstname;
}

public String getLastName() {
    return lastname;
}

public String getEmail() {
    return email;
}

public String getStudentType() {
    return stdtype;
}

public Date getDateOfJoining() {
    return dateofjoining;
}
 @Override
public String toString() {
    return stdid + "," + firstname + "," + lastname + "," + email + "," + dateofjoining;
}

}
