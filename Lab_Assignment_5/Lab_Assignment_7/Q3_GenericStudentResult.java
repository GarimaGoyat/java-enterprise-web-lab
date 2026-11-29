import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.Optional;

class Result<T extends Number> {
    private final String studentName;
    private final List<T> marks;
    private final double maxMarksPerSubject;

    public Result(String studentName, List<T> marks, double maxMarksPerSubject) {
        // 5. Use Objects.requireNonNull() to validate required inputs
        this.studentName = Objects.requireNonNull(studentName, "Student name cannot be null");
        this.marks = marks; // Allowed to be null/empty to demonstrate Optional handling
        if (maxMarksPerSubject <= 0) {
            throw new IllegalArgumentException("Maximum marks per subject must be positive.");
        }
        this.maxMarksPerSubject = maxMarksPerSubject;
    }

    // 2. Calculate percentage using numeric conversion methods
    public Optional<Double> calculatePercentage() {
        if (marks == null || marks.isEmpty()) {
            return Optional.empty();
        }
        double totalObtained = 0.0;
        for (T mark : marks) {
            Objects.requireNonNull(mark, "Individual subject mark cannot be null");
            totalObtained += mark.doubleValue();
        }
        double totalMax = marks.size() * maxMarksPerSubject;
        return Optional.of((totalObtained / totalMax) * 100.0);
    }

    // 3. Determine whether the student has passed based on a specified threshold
    public boolean hasPassed(double passThresholdPercentage) {
        return calculatePercentage()
                .map(pct -> pct >= passThresholdPercentage)
                .orElse(false);
    }

    // 4. Display the result using Optional if the marks are available
    public void displayResult(double passThresholdPercentage) {
        System.out.println("Student: " + studentName);
        calculatePercentage().ifPresentOrElse(
                pct -> {
                    System.out.printf("  Percentage: %.2f%%%n", pct);
                    System.out.println("  Status (Threshold " + passThresholdPercentage + "%): "
                            + (pct >= passThresholdPercentage ? "PASSED" : "FAILED"));
                },
                () -> System.out.println("  Result unavailable: No marks recorded for this student.")
        );
    }
}

public class Q3_GenericStudentResult {
    public static void main(String[] args) {
        // Student with Integer marks
        Result<Integer> r1 = new Result<>("Aarav", Arrays.asList(85, 78, 92, 88), 100.0);
        r1.displayResult(40.0);

        // Student with Double marks below threshold
        Result<Double> r2 = new Result<>("Diya", Arrays.asList(32.5, 41.0, 35.5, 38.0), 100.0);
        r2.displayResult(40.0);

        // Student with unavailable (null) marks handled gracefully via Optional
        Result<Integer> r3 = new Result<>("Kabir", null, 100.0);
        r3.displayResult(40.0);

        // Demonstrating Objects.requireNonNull validation on required input
        try {
            new Result<>(null, Arrays.asList(90, 95), 100.0);
        } catch (NullPointerException e) {
            System.out.println("Validation caught: " + e.getMessage());
        }
    }
}
