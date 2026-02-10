package student;
import java.sql.*;

public class StudentDBOp {
    
    public void addStudent(StudentDetails s,int hours)
    {
        String sql="insert into Students"+"(first_name,last_name,email,std_type,fees,hours,date_of_joining)"+"values(?,?,?,?,?,?,?)";
        try(Connection con=StudentDBCon.getConnection();
            PreparedStatement ps=con.prepareStatement(sql)){
                ps.setString(1,s.getFirstName());
                ps.setString(2, s.getLastName());
                ps.setString(3, s.getEmail());
                ps.setString(4, s.getStudentType());
                ps.setDouble(5, s.calculateFees());
                ps.setInt(6, s instanceof PartTimeStudent ? ((PartTimeStudent)s).getHours() : 0);
                ps.setDate(7, s.getDateOfJoining());
                ps.executeUpdate();
            System.out.println("Student added successfully");

    } catch (SQLException e) {
        e.printStackTrace();
    }
    }



    public void removeStudent(int id)
    {
        String sql="delete from Students where std_id=?";
        try(Connection con=StudentDBCon.getConnection();
             PreparedStatement ps=con.prepareStatement(sql))
             {
                ps.setInt(1,id);
                ps.executeUpdate();
                System.out.println("Student Removed");
             }
        catch(Exception e)
        {
            e.printStackTrace();
        }
    }



    public void viewStudents()
    {
        String sql="select * from Students";
        try(Connection con=StudentDBCon.getConnection();
             Statement st=con.createStatement();
              ResultSet rs=st.executeQuery(sql))
             {
                while(rs.next())
                {
                    System.out.println(
                        rs.getInt("std_id")+" | "+
                        rs.getString("first_name")+" | "+
                        rs.getString("last_name")+" | "+
                        rs.getString("email")+" | "+
                        rs.getDouble("fees")+" | "+
                        rs.getDate("date_of_joining")
                        );
                }
             }
             catch(Exception e)
             {
                e.printStackTrace();
             }
    }

 


    public void viewStudentsOrderBy(String orderBy)
    {
        String sql="select * from Students order by "+orderBy;
        try(Connection con=StudentDBCon.getConnection();
             Statement st=con.createStatement();
              ResultSet rs=st.executeQuery(sql);)
             {
                while(rs.next())
                {
                    System.out.println(
                        rs.getInt("std_id")+" | "+
                        rs.getString("first_name")+" | "+
                        rs.getString("last_name")+" | "+
                        rs.getString("email")+" | "+
                        rs.getDouble("fees")+" | "+
                        rs.getDate("date_of_joining")
                        );
                }
             }
             catch(Exception e)
             {
                e.printStackTrace();
             }
    }



    public void viewStudentById(int id)
    {
        String sql="select * from Students where std_id=?";
        try(Connection con=StudentDBCon.getConnection();
             PreparedStatement ps=con.prepareStatement(sql))
             {
                ps.setInt(1,id);
                ResultSet rs=ps.executeQuery();
                if(rs.next())
                {
                    System.out.println(
                        rs.getInt("std_id")+" | "+
                        rs.getString("first_name")+" | "+
                        rs.getString("last_name")+" | "+
                        rs.getString("email")+" | "+
                        rs.getDouble("fees")
                        
                    );
                }
                else{
                    System.out.println("Student Not Found");
                }
             }
             catch(Exception e)
             {
                e.printStackTrace();
             }
    }

}
