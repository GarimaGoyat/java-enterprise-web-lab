import java.sql.*;
import java.util.Scanner;

public class Q1_StudentJDBCManagement {
    // Update DB_URL, USER, and PASS according to your local MySQL configuration
    // (For SQLite, use: "jdbc:sqlite:CollegeDB.db" and omit user/password)
    private static final String SERVER_URL = "jdbc:mysql://localhost:3306/?useSSL=false&allowPublicKeyRetrieval=true";
    private static final String DB_URL = "jdbc:mysql://localhost:3306/CollegeDB?useSSL=false&allowPublicKeyRetrieval=true";
    private static final String USER = "root";
    private static final String PASS = "root";

    // Initialize CollegeDB database and Student table
    public static void initializeDatabase() throws SQLException {
        try (Connection conn = DriverManager.getConnection(SERVER_URL, USER, PASS);
             Statement stmt = conn.createStatement()) {
            stmt.executeUpdate("CREATE DATABASE IF NOT EXISTS CollegeDB");
        }

        String createTableSQL = "CREATE TABLE IF NOT EXISTS Student ("
                + "student_id INT PRIMARY KEY, "
                + "name VARCHAR(100) NOT NULL, "
                + "department VARCHAR(50) NOT NULL, "
                + "email VARCHAR(100) UNIQUE NOT NULL, "
                + "marks DOUBLE NOT NULL"
                + ")";

        try (Connection conn = DriverManager.getConnection(DB_URL, USER, PASS);
             Statement stmt = conn.createStatement()) {
            stmt.executeUpdate(createTableSQL);
            System.out.println("Database 'CollegeDB' and table 'Student' are ready.");
        }
    }

    // 1. Insert a new student record using PreparedStatement
    public static void insertStudent(Connection conn, int id, String name, String dept, String email, double marks) {
        String insertSQL = "INSERT INTO Student (student_id, name, department, email, marks) VALUES (?, ?, ?, ?, ?)";
        try (PreparedStatement pstmt = conn.prepareStatement(insertSQL)) {
            pstmt.setInt(1, id);
            pstmt.setString(2, name);
            pstmt.setString(3, dept);
            pstmt.setString(4, email);
            pstmt.setDouble(5, marks);

            int rows = pstmt.executeUpdate();
            if (rows > 0) {
                System.out.println("Inserted student record successfully (ID: " + id + ").");
            }
        } catch (SQLException e) {
            System.err.println("Insert failed: " + e.getMessage());
        }
    }

    // 2. Display all student records using PreparedStatement and ResultSet
    public static void displayAllStudents(Connection conn) {
        String selectAllSQL = "SELECT student_id, name, department, email, marks FROM Student";
        try (PreparedStatement pstmt = conn.prepareStatement(selectAllSQL);
             ResultSet rs = pstmt.executeQuery()) {

            System.out.println("\n--- All Student Records ---");
            System.out.printf("%-10s %-20s %-12s %-25s %-8s%n", "ID", "Name", "Department", "Email", "Marks");
            System.out.println("-------------------------------------------------------------------------------");
            boolean found = false;
            while (rs.next()) {
                found = true;
                System.out.printf("%-10d %-20s %-12s %-25s %-8.2f%n",
                        rs.getInt("student_id"),
                        rs.getString("name"),
                        rs.getString("department"),
                        rs.getString("email"),
                        rs.getDouble("marks"));
            }
            if (!found) {
                System.out.println("No student records found.");
            }
        } catch (SQLException e) {
            System.err.println("Error fetching students: " + e.getMessage());
        }
    }

    // 3. Search for a student using their ID via PreparedStatement and ResultSet
    public static void searchStudentById(Connection conn, int studentId) {
        String searchSQL = "SELECT student_id, name, department, email, marks FROM Student WHERE student_id = ?";
        try (PreparedStatement pstmt = conn.prepareStatement(searchSQL)) {
            pstmt.setInt(1, studentId);

            try (ResultSet rs = pstmt.executeQuery()) {
                System.out.println("\n--- Search Result for Student ID: " + studentId + " ---");
                if (rs.next()) {
                    System.out.println("Student ID : " + rs.getInt("student_id"));
                    System.out.println("Name       : " + rs.getString("name"));
                    System.out.println("Department : " + rs.getString("department"));
                    System.out.println("Email      : " + rs.getString("email"));
                    System.out.println("Marks      : " + rs.getDouble("marks"));
                } else {
                    System.out.println("No student found with ID: " + studentId);
                }
            }
        } catch (SQLException e) {
            System.err.println("Search failed: " + e.getMessage());
        }
    }

    public static void main(String[] args) {
        try {
            initializeDatabase();

            try (Connection conn = DriverManager.getConnection(DB_URL, USER, PASS);
                 Scanner scanner = new Scanner(System.in)) {

                // Insert sample records
                insertStudent(conn, 101, "Garima Goyat", "CSE", "garima@thapar.edu", 94.5);
                insertStudent(conn, 102, "Aarav Sharma", "ECE", "aarav@thapar.edu", 88.0);
                insertStudent(conn, 103, "Diya Verma", "COE", "diya@thapar.edu", 91.2);

                // Display all records
                displayAllStudents(conn);

                // Search student by ID
                System.out.print("\nEnter Student ID to search: ");
                int searchId = scanner.hasNextInt() ? scanner.nextInt() : 101;
                searchStudentById(conn, searchId);
            }
        } catch (SQLException e) {
            System.err.println("Database connection error: " + e.getMessage());
            System.err.println("Ensure MySQL is running and MySQL Connector/J is in your classpath.");
        }
    }
}
