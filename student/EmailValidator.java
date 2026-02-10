package student;
import java.util.regex.Pattern;

public class EmailValidator {
    public static boolean isValid(String email)
    {
        String regex="^[A-Za-z0-9+_.-]+@(.+)$";
        return Pattern.matches(regex,email);
    }
}
