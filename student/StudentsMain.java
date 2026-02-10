package student;
import java.util.*;
import java.sql.Date;

public class StudentsMain {
    public static void main(String[] args)
    {
        Scanner sc=new Scanner(System.in);
        StudentDBOp op=new StudentDBOp();
        while(true)
        {
            System.out.println("\n--- Student Management System ---");
            System.out.println("1. Add FullTime Student");
            System.out.println("2. Add PartTime Student");
            System.out.println("3. Remove Student");
            System.out.println("4. View Student");
            System.out.println("5. View All Students");
            System.out.println("6. Sort by ID");
            System.out.println("7. Sort by First Name");
            System.out.println("8. Sort by Date of Joining");
            System.out.println("9. Exit");

            int choice=sc.nextInt();
            sc.nextLine();
            switch(choice)
            {
                case 1:System.out.print("Email:");
                       String email=sc.nextLine();
                       if(!EmailValidator.isValid(email))
                       {
                        System.out.println("Ivalid Email");
                        break;
                       }
                       System.out.print("First name:  ");
                       String fn=sc.nextLine();
                       System.out.print("Last namee:  ");
                       String ln=sc.nextLine();
                       System.out.println("Fees:  ");
                       double fees=sc.nextDouble();
                       op.addStudent(new FullTimeStudent(fn, ln, email, fees, new Date(System.currentTimeMillis())), 0);
                       break;
                case 2:System.out.print("Email: ");
                       email = sc.nextLine();
                       if (!EmailValidator.isValid(email)) {
                          System.out.println("Invalid Email");

                          break;
                        }

                        System.out.print("First Name: ");
                        fn = sc.nextLine();
                        System.out.print("Last Name: ");
                        ln = sc.nextLine();
                        System.out.print("Hours: ");
                        int hrs = sc.nextInt();
                        op.addStudent(new PartTimeStudent(fn, ln, email,hrs, new Date(System.currentTimeMillis())), hrs);
                        break;
                case 3:System.out.print("Enter Student ID: ");
                       op.removeStudent(sc.nextInt());
                       break; 
                case 4:System.out.print("Enter Student ID: ");
                       op.viewStudentById(sc.nextInt());
                       break; 
                case 5:op.viewStudents();
                       break;
                case 6:op.viewStudentsOrderBy("std_id");
                       break;
                case 7:op.viewStudentsOrderBy("first_name");
                       break;
                case 8:op.viewStudentsOrderBy("date_of_joining");
                       break;
                case 9:System.exit(0);
                sc.close();
            }
        }
    }
}
