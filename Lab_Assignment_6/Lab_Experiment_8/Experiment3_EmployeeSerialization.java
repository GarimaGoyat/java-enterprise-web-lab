import java.io.EOFException;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

class Employee implements Serializable {
    private static final long serialVersionUID = 1L;

    private int employeeId;
    private String name;
    private String department;
    private double salary;

    public Employee(int employeeId, String name, String department, double salary) {
        this.employeeId = employeeId;
        this.name = name;
        this.department = department;
        this.salary = salary;
    }

    public int getEmployeeId() {
        return employeeId;
    }

    public String getName() {
        return name;
    }

    public String getDepartment() {
        return department;
    }

    public double getSalary() {
        return salary;
    }

    @Override
    public String toString() {
        return String.format("Employee [ID=%d, Name=%-15s, Department=%-12s, Salary=$%.2f]",
                employeeId, name, department, salary);
    }
}

public class Experiment3_EmployeeSerialization {

    // Serialize multiple Employee objects into a file using ObjectOutputStream
    public static void serializeEmployees(String filePath, List<Employee> employees) {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(filePath))) {
            for (Employee emp : employees) {
                oos.writeObject(emp);
            }
            System.out.println("Successfully serialized " + employees.size()
                    + " employee records to '" + filePath + "'.");
        } catch (IOException e) {
            System.err.println("Serialization error: " + e.getMessage());
        }
    }

    // Retrieve Employee objects from a file using ObjectInputStream
    public static List<Employee> deserializeEmployees(String filePath) {
        List<Employee> employees = new ArrayList<>();
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(filePath))) {
            while (true) {
                try {
                    Employee emp = (Employee) ois.readObject();
                    employees.add(emp);
                } catch (EOFException e) {
                    // Reached end of stream cleanly
                    break;
                }
            }
        } catch (IOException | ClassNotFoundException e) {
            System.err.println("Deserialization error: " + e.getMessage());
        }
        return employees;
    }

    public static void main(String[] args) {
        String dataFile = "employees.ser";

        List<Employee> employeeList = Arrays.asList(
                new Employee(1001, "Rohan Mehta", "Engineering", 95000.00),
                new Employee(1002, "Ananya Kapoor", "Product", 88500.50),
                new Employee(1003, "Vikram Singh", "Data Science", 102000.00),
                new Employee(1004, "Sneha Patel", "HR", 72000.00)
        );

        // Serialize employee objects
        serializeEmployees(dataFile, employeeList);

        // Deserialize and display employee objects
        System.out.println("\n--- Deserialized Employee Records ---");
        List<Employee> retrievedEmployees = deserializeEmployees(dataFile);
        for (Employee emp : retrievedEmployees) {
            System.out.println(emp);
        }
    }
}
