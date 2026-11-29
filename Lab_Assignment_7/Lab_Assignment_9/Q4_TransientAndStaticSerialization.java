import java.io.*;

class UserAccount implements Serializable {
    private static final long serialVersionUID = 1L;

    private String userId;
    private String username;
    private transient String password; // Marked transient: excluded from serialization
    public static int loginCount = 0;  // Static field: belongs to the class, not serialized per instance

    public UserAccount(String userId, String username, String password) {
        this.userId = userId;
        this.username = username;
        this.password = password;
    }

    public void login() {
        loginCount++;
        System.out.println("User '" + username + "' logged in. Current static loginCount = " + loginCount);
    }

    @Override
    public String toString() {
        return String.format("UserAccount [userId=%s, username=%s, password=%s, static loginCount=%d]",
                userId, username, password, loginCount);
    }
}

public class Q4_TransientAndStaticSerialization {
    public static void main(String[] args) {
        String filename = "user_account.ser";

        UserAccount account = new UserAccount("USR-101", "garima_goyat", "SuperSecret@123");
        account.login();
        account.login(); // loginCount is now 2

        System.out.println("\nBefore Serialization:");
        System.out.println("  " + account);

        // Serialize UserAccount object
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(filename))) {
            oos.writeObject(account);
            System.out.println("\nSerialized UserAccount to " + filename);
        } catch (IOException e) {
            System.err.println("Serialization error: " + e.getMessage());
        }

        // Modify static loginCount in JVM memory after serialization to show static fields are not restored from stream
        UserAccount.loginCount = 99;
        System.out.println("Modified in-memory static UserAccount.loginCount to 99 after serialization.");

        // Deserialize UserAccount object
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(filename))) {
            UserAccount restoredAccount = (UserAccount) ois.readObject();

            System.out.println("\nAfter Deserialization:");
            System.out.println("  " + restoredAccount);
            System.out.println("\nKey Observations:");
            System.out.println("1. Transient field 'password' is null because transient fields are skipped during serialization.");
            System.out.println("2. Static field 'loginCount' shows 99 (the current class-level value in JVM), NOT 2,");
            System.out.println("   because static variables belong to the Class metadata rather than an object's instance state.");
        } catch (IOException | ClassNotFoundException e) {
            System.err.println("Deserialization error: " + e.getMessage());
        }
    }
}
