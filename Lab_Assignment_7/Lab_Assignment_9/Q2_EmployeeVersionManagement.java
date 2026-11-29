import java.io.*;

// Evolved Employee class containing original fields + newly added department & joiningYear
// retaining the exact same serialVersionUID = 100L for backward compatibility.
class Employee implements Serializable {
    private static final long serialVersionUID = 100L;

    // Original fields
    private int employeeId;
    private String name;
    private double salary;

    // Newly added fields in Version 2
    private String department;
    private int joiningYear;

    // Constructor representing Version 1 (original fields only)
    public Employee(int employeeId, String name, double salary) {
        this.employeeId = employeeId;
        this.name = name;
        this.salary = salary;
    }

    // Constructor representing Version 2 (with department and joiningYear)
    public Employee(int employeeId, String name, double salary, String department, int joiningYear) {
        this.employeeId = employeeId;
        this.name = name;
        this.salary = salary;
        this.department = department;
        this.joiningYear = joiningYear;
    }

    @Override
    public String toString() {
        return String.format("Employee [ID=%d, Name=%s, Salary=%.2f, Department=%s, JoiningYear=%d]",
                employeeId, name, salary, department, joiningYear);
    }
}

// Separate class with a mismatched serialVersionUID to demonstrate InvalidClassException
class EmployeeIncompatibleUID implements Serializable {
    private static final long serialVersionUID = 999L; // Differs from 100L
    private int employeeId;
    private String name;
    private double salary;
}

public class Q2_EmployeeVersionManagement {

    // Simulates writing a legacy Version 1 serialized stream (having only employeeId, name, salary)
    // with serialVersionUID = 100L
    private static void writeLegacyV1EmployeeFile(String filename) throws IOException {
        // Using a custom ObjectOutputStream or writing an object whose class descriptor matches V1
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(filename))) {
            Employee emp1 = new Employee(101, "Aarav Sharma", 75000.0);
            Employee emp2 = new Employee(102, "Priya Verma", 82000.0);
            oos.writeObject(emp1);
            oos.writeObject(emp2);
        }
    }

    public static void main(String[] args) {
        String file = "employees_v1.ser";

        try {
            // Step 1-3: Serialize employee records with original fields (department=null, joiningYear=0)
            writeLegacyV1EmployeeFile(file);
            System.out.println("1. Serialized original Employee records (serialVersionUID = 100L).");

            // Step 4-5: Deserialize into evolved Employee class retaining serialVersionUID = 100L
            System.out.println("\n2. Deserializing into evolved Employee class (same serialVersionUID = 100L):");
            try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(file))) {
                Employee e1 = (Employee) ois.readObject();
                Employee e2 = (Employee) ois.readObject();
                System.out.println("   " + e1);
                System.out.println("   " + e2);
                System.out.println("   -> Note: Newly added fields take default values (department = null, joiningYear = 0) when absent in stream.");
            }

            // Step 6: Demonstrate what happens when serialVersionUID differs
            System.out.println("\n3. Demonstrating mismatched serialVersionUID behavior:");
            try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(file)) {
                @Override
                protected ObjectStreamClass readClassDescriptor() throws IOException, ClassNotFoundException {
                    ObjectStreamClass desc = super.readClassDescriptor();
                    if (desc.getName().equals("Employee")) {
                        // Force lookup against EmployeeIncompatibleUID (serialVersionUID = 999L)
                        return ObjectStreamClass.lookup(EmployeeIncompatibleUID.class);
                    }
                    return desc;
                }
            }) {
                ois.readObject();
            } catch (InvalidClassException ice) {
                System.out.println("   Caught InvalidClassException as expected!");
                System.out.println("   Reason: " + ice.getMessage());
                System.out.println("   Explanation: When serialVersionUID in the modified class differs from the UID stored");
                System.out.println("   in the serialized byte stream, JVM rejects deserialization to prevent data corruption.");
            }

        } catch (IOException | ClassNotFoundException e) {
            e.printStackTrace();
        }
    }
}
