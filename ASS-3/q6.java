class InvalidUsernameException extends Exception {

    public InvalidUsernameException(String message) {
        super(message);
    }
}

class InvalidPasswordException extends Exception {

    public InvalidPasswordException(String message) {
        super(message);
    }
}

class AccountLockedException extends Exception {

    public AccountLockedException(String message) {
        super(message);
    }
}

class LoginSystem {

    private String correctUsername = "admin";
    private String correctPassword = "1234";

    private int failedAttempts = 0;
    private final int MAX_ATTEMPTS = 3;
    private boolean locked = false;

    public void login(String username, String password)
            throws InvalidUsernameException,
                   InvalidPasswordException,
                   AccountLockedException {

        if (locked) {
            throw new AccountLockedException(
                    "Account is locked.");
        }

        if (!username.equals(correctUsername)) {

            failedAttempts++;

            if (failedAttempts >= MAX_ATTEMPTS) {
                locked = true;

                throw new AccountLockedException(
                        "Account locked after maximum failed attempts.");
            }

            throw new InvalidUsernameException(
                    "Invalid username. Attempt "
                            + failedAttempts + "/"
                            + MAX_ATTEMPTS);
        }

        if (!password.equals(correctPassword)) {

            failedAttempts++;

            if (failedAttempts >= MAX_ATTEMPTS) {
                locked = true;

                throw new AccountLockedException(
                        "Account locked after maximum failed attempts.");
            }

            throw new InvalidPasswordException(
                    "Invalid password. Attempt "
                            + failedAttempts + "/"
                            + MAX_ATTEMPTS);
        }

        failedAttempts = 0;
        System.out.println("Login successful!");
    }
}

public class q6 {

    public static void main(String[] args) {

        LoginSystem system = new LoginSystem();

        String[][] attempts = {
                {"admin", "1111"},
                {"admin", "2222"},
                {"admin", "3333"},
                {"admin", "1234"}
        };

        for (String[] attempt : attempts) {

            try {

                System.out.println(
                        "\nTrying username: " + attempt[0]);

                system.login(attempt[0], attempt[1]);

                break;

            } catch (InvalidUsernameException e) {
                System.out.println("Username Error: "
                        + e.getMessage());

            } catch (InvalidPasswordException e) {
                System.out.println("Password Error: "
                        + e.getMessage());

            } catch (AccountLockedException e) {
                System.out.println("Account Error: "
                        + e.getMessage());
                break;

            } finally {
                System.out.println("Login attempt completed.");
            }
        }
    }
}