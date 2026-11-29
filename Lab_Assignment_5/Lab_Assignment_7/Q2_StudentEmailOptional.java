import java.util.NoSuchElementException;
import java.util.Optional;

public class Q2_StudentEmailOptional {

    public static void main(String[] args) {
        // 1. Create an Optional containing an email address
        Optional<String> presentEmail = Optional.of("student@thapar.edu");

        // 2. Create an empty Optional
        Optional<String> emptyEmail = Optional.empty();

        // 3. Display the email using ifPresent()
        System.out.print("Present email check: ");
        presentEmail.ifPresent(email -> System.out.println("Student Email: " + email));

        System.out.print("Empty email check (ifPresent): ");
        emptyEmail.ifPresent(email -> System.out.println("Student Email: " + email));
        System.out.println("(Nothing printed above because Optional is empty)");

        // 4. Use orElse() to provide a default email address
        String email1 = presentEmail.orElse("default@university.edu");
        String email2 = emptyEmail.orElse("default@university.edu");
        System.out.println("Resolved presentEmail with orElse: " + email1);
        System.out.println("Resolved emptyEmail with orElse: " + email2);

        // 5. Use orElseThrow() to handle a missing email value
        try {
            System.out.println("Attempting orElseThrow on presentEmail: "
                    + presentEmail.orElseThrow(() -> new NoSuchElementException("Email address is missing!")));
            System.out.println("Attempting orElseThrow on emptyEmail...");
            emptyEmail.orElseThrow(() -> new NoSuchElementException("Email address is missing!"));
        } catch (NoSuchElementException e) {
            System.out.println("Caught Exception: " + e.getMessage());
        }
    }
}
