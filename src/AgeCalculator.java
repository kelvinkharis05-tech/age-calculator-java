import java.time.LocalDate;
import java.time.Period;

public class AgeCalculator {
    private LocalDate dateOfBirth;

    // Constructor to initialize the date of birth
    public AgeCalculator(LocalDate dateOfBirth) {
        this.dateOfBirth = dateOfBirth;
    }

    // Method to calculate age
    public int calculateAge() {
        LocalDate currentDate = LocalDate.now();

        // Ensure the date of birth is not in the future
        if (dateOfBirth.isAfter(currentDate)) {
            throw new IllegalArgumentException("Date of birth cannot be in the future.");
        }

        return Period.between(dateOfBirth, currentDate).getYears();
    }
}