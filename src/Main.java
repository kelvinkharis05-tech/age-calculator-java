import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");

        System.out.println("=== Age Calculator ===");
        System.out.print("Enter your date of birth (Format: YYYY-MM-DD): ");
        String inputDate = scanner.nextLine();

        try {
            // Parse the input string to a LocalDate object
            LocalDate dob = LocalDate.parse(inputDate, formatter);

            // Instantiate the AgeCalculator class by passing the date of birth
            AgeCalculator calculator = new AgeCalculator(dob);

            // Call the method on the instantiated object to get the age
            int age = calculator.calculateAge();

            System.out.println("You are " + age + " years old.");

        } catch (DateTimeParseException e) {
            System.out.println("Invalid date format! Please use YYYY-MM-DD.");
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        } finally {
            scanner.close();
        }
    }
}