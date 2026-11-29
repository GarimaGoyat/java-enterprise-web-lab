import java.io.*;
import java.util.*;

class Student implements Serializable {
    private static final long serialVersionUID = 1L;

    private int studentId;
    private String name;
    private String department;
    private double cgpa;

    public Student(int studentId, String name, String department, double cgpa) {
        this.studentId = studentId;
        this.name = name;
        this.department = department;
        this.cgpa = cgpa;
    }

    @Override
    public String toString() {
        return String.format("Student [ID=%d, Name=%-15s, Department=%-8s, CGPA=%.2f]",
                studentId, name, department, cgpa);
    }
}

public class Q1_StudentSerialization {
    public static void main(String[] args) {
        String filename = "students.dat";
        Scanner scanner = new Scanner(System.in);
        List<Student> students = new ArrayList<>();

        System.out.print("Enter number of students to record (minimum 3): ");
        int count = 3;
        if (scanner.hasNextInt()) {
            count = Math.max(3, scanner.nextInt());
            scanner.nextLine();
        }

        for (int i = 1; i <= count; i++) {
            System.out.println("\nEnter details for Student " + i + ":");
            System.out.print("  Student ID : ");
            int id = Integer.parseInt(scanner.nextLine().trim());
            System.out.print("  Name       : ");
            String name = scanner.nextLine().trim();
            System.out.print("  Department : ");
            String dept = scanner.nextLine().trim();
            System.out.print("  CGPA       : ");
            double cgpa = Double.parseDouble(scanner.nextLine().trim());

            students.add(new Student(id, name, dept, cgpa));
        }

        // Serialize Student objects to students.dat
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(filename))) {
            oos.writeObject(students);
            System.out.println("\nSuccessfully serialized " + students.size() + " student records to " + filename);
        } catch (IOException e) {
            System.err.println("Serialization IOException: " + e.getMessage());
        }

        // Deserialize Student objects from students.dat
        System.out.println("\n--- Deserializing Student Records from " + filename + " ---");
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(filename))) {
            @SuppressWarnings("unchecked")
            List<Student> deserializedStudents = (List<Student>) ois.readObject();
            for (Student s : deserializedStudents) {
                System.out.println(s);
            }
        } catch (IOException e) {
            System.err.println("Deserialization IOException: " + e.getMessage());
        } catch (ClassNotFoundException e) {
            System.err.println("ClassNotFoundException: " + e.getMessage());
        } finally {
            scanner.close();
        }
    }
}
