import java.sql.*;
import java.util.Scanner;

public class Q2_BankMoneyTransferJDBC {
    // Update DB_URL, USER, and PASS according to your local MySQL configuration
    private static final String SERVER_URL = "jdbc:mysql://localhost:3306/?useSSL=false&allowPublicKeyRetrieval=true";
    private static final String DB_URL = "jdbc:mysql://localhost:3306/CollegeDB?useSSL=false&allowPublicKeyRetrieval=true";
    private static final String USER = "root";
    private static final String PASS = "root";

    // Create Account table and seed sample records
    public static void setupAccounts(Connection conn) throws SQLException {
        String createTableSQL = "CREATE TABLE IF NOT EXISTS Account ("
                + "account_no INT PRIMARY KEY, "
                + "account_holder VARCHAR(100) NOT NULL, "
                + "balance DOUBLE NOT NULL"
                + ")";

        try (Statement stmt = conn.createStatement()) {
            stmt.executeUpdate(createTableSQL);
        }

        // Insert sample accounts if they don't already exist
        String insertSampleSQL = "INSERT IGNORE INTO Account (account_no, account_holder, balance) VALUES (?, ?, ?)";
        try (PreparedStatement pstmt = conn.prepareStatement(insertSampleSQL)) {
            pstmt.setInt(1, 1001);
            pstmt.setString(2, "Rohan Mehta");
            pstmt.setDouble(3, 5000.00);
            pstmt.executeUpdate();

            pstmt.setInt(1, 1002);
            pstmt.setString(2, "Ananya Kapoor");
            pstmt.setDouble(3, 3000.00);
            pstmt.executeUpdate();
        }
    }

    public static void displayAccounts(Connection conn) throws SQLException {
        String query = "SELECT account_no, account_holder, balance FROM Account";
        try (PreparedStatement pstmt = conn.prepareStatement(query);
             ResultSet rs = pstmt.executeQuery()) {
            System.out.println("\n--- Current Bank Account Balances ---");
            while (rs.next()) {
                System.out.printf("Account No: %d | Holder: %-16s | Balance: %.2f%n",
                        rs.getInt("account_no"),
                        rs.getString("account_holder"),
                        rs.getDouble("balance"));
            }
        }
    }

    // Perform atomic money transfer using JDBC transaction management
    public static void transferMoney(Connection conn, int senderAcc, int receiverAcc, double amount) {
        if (amount <= 0) {
            System.out.println("Transfer amount must be positive.");
            return;
        }
        if (senderAcc == receiverAcc) {
            System.out.println("Sender and receiver accounts must be different.");
            return;
        }

        String checkBalanceSQL = "SELECT balance FROM Account WHERE account_no = ? FOR UPDATE";
        String deductSQL = "UPDATE Account SET balance = balance - ? WHERE account_no = ?";
        String creditSQL = "UPDATE Account SET balance = balance + ? WHERE account_no = ?";

        try {
            // Start transaction control
            conn.setAutoCommit(false);

            // 1. Verify sender exists and has sufficient balance
            double senderBalance;
            try (PreparedStatement checkStmt = conn.prepareStatement(checkBalanceSQL)) {
                checkStmt.setInt(1, senderAcc);
                try (ResultSet rs = checkStmt.executeQuery()) {
                    if (!rs.next()) {
                        throw new SQLException("Sender account " + senderAcc + " does not exist.");
                    }
                    senderBalance = rs.getDouble("balance");
                }
            }

            if (senderBalance < amount) {
                throw new SQLException("Insufficient balance in sender account " + senderAcc
                        + " (Available: " + senderBalance + ", Required: " + amount + ").");
            }

            // 2. Deduct transfer amount from sender's account
            try (PreparedStatement deductStmt = conn.prepareStatement(deductSQL)) {
                deductStmt.setDouble(1, amount);
                deductStmt.setInt(2, senderAcc);
                int rowsDeducted = deductStmt.executeUpdate();
                if (rowsDeducted != 1) {
                    throw new SQLException("Failed to deduct amount from sender account.");
                }
            }

            // 3. Add transfer amount to receiver's account
            try (PreparedStatement creditStmt = conn.prepareStatement(creditSQL)) {
                creditStmt.setDouble(1, amount);
                creditStmt.setInt(2, receiverAcc);
                int rowsCredited = creditStmt.executeUpdate();
                if (rowsCredited != 1) {
                    throw new SQLException("Receiver account " + receiverAcc + " does not exist.");
                }
            }

            // Both operations succeeded -> commit transaction
            conn.commit();
            System.out.printf("SUCCESS: Transferred %.2f from Account %d to Account %d.%n",
                    amount, senderAcc, receiverAcc);

        } catch (SQLException e) {
            System.err.println("TRANSACTION FAILED: " + e.getMessage());
            try {
                System.err.println("Rolling back all changes...");
                conn.rollback();
                System.err.println("Rollback complete. Database state preserved.");
            } catch (SQLException rollbackEx) {
                System.err.println("Rollback error: " + rollbackEx.getMessage());
            }
        } finally {
            try {
                conn.setAutoCommit(true);
            } catch (SQLException e) {
                System.err.println("Failed to reset autoCommit: " + e.getMessage());
            }
        }
    }

    public static void main(String[] args) {
        try {
            // Ensure database exists
            try (Connection initConn = DriverManager.getConnection(SERVER_URL, USER, PASS);
                 Statement stmt = initConn.createStatement()) {
                stmt.executeUpdate("CREATE DATABASE IF NOT EXISTS CollegeDB");
            }

            try (Connection conn = DriverManager.getConnection(DB_URL, USER, PASS);
                 Scanner scanner = new Scanner(System.in)) {

                setupAccounts(conn);
                displayAccounts(conn);

                System.out.println("\n--- Initiate Money Transfer ---");
                System.out.print("Enter Sender Account No   : ");
                int sender = scanner.nextInt();
                System.out.print("Enter Receiver Account No : ");
                int receiver = scanner.nextInt();
                System.out.print("Enter Transfer Amount     : ");
                double amount = scanner.nextDouble();

                transferMoney(conn, sender, receiver, amount);
                displayAccounts(conn);
            }
        } catch (SQLException e) {
            System.err.println("Database connection error: " + e.getMessage());
        }
    }
}
