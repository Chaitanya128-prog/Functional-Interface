import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

interface SecurityUtils {
    static boolean isStrongPassword(String password) {
        return password.length() >= 8 && password.matches(".*[A-Z].*") && password.matches(".*[0-9].*");
    }
}

interface UnitConverter {
    static double kmToMiles(double km) { return km * 0.621371; }
    static double kgToLbs(double kg) { return kg * 2.20462; }
}

interface DateUtils {
    static String formatDate(LocalDate date, String pattern) {
        return date.format(DateTimeFormatter.ofPattern(pattern));
    }
}

public class StaticMethodsDemo {
    public static void main(String[] args) {
        System.out.println("Password strong: " + SecurityUtils.isStrongPassword("Abc12345"));
        System.out.println("10 km = " + UnitConverter.kmToMiles(10) + " miles");
        System.out.println("Date: " + DateUtils.formatDate(LocalDate.now(), "dd/MM/yyyy"));
    }
}
