import java.util.function.*;

public class FunctionalInterfacesDemo {
    public static void main(String[] args) {
        // Temperature Alert System
        Predicate<Double> tempAlert = temp -> temp > 40.0;
        System.out.println("Temperature Alert: " + tempAlert.test(42.5));

        // String Length Checker
        Function<String, Integer> lengthChecker = str -> str.length();
        System.out.println("Length: " + lengthChecker.apply("Hello Functional Interface"));

        // Background Job Execution
        Runnable job = () -> System.out.println("Running background job...");
        job.run();
    }
}
