import java.io.*;
import java.util.*;

class Course implements Serializable {
    private static final long serialVersionUID = 1L;
    private String courseCode;
    private String courseTitle;

    public Course(String courseCode, String courseTitle) {
        this.courseCode = courseCode;
        this.courseTitle = courseTitle;
    }

    public String getCourseCode() {
        return courseCode;
    }

    @Override
    public String toString() {
        return courseCode + " (" + courseTitle + ")";
    }
}

class Faculty implements Serializable {
    private static final long serialVersionUID = 1L;
    private String facultyId;
    private String name;
    private List<Course> courses;

    public Faculty(String facultyId, String name) {
        this.facultyId = facultyId;
        this.name = name;
        this.courses = new ArrayList<>();
    }

    public void assignCourse(Course course) {
        courses.add(course);
    }

    public String getName() {
        return name;
    }

    public List<Course> getCourses() {
        return courses;
    }
}

class Department implements Serializable {
    private static final long serialVersionUID = 1L;
    private String deptName;
    private List<Faculty> facultyMembers;

    public Department(String deptName) {
        this.deptName = deptName;
        this.facultyMembers = new ArrayList<>();
    }

    public void addFaculty(Faculty faculty) {
        facultyMembers.add(faculty);
    }

    public String getDeptName() {
        return deptName;
    }

    public List<Faculty> getFacultyMembers() {
        return facultyMembers;
    }
}

public class Q3_ObjectGraphSerialization {
    public static void main(String[] args) {
        String filename = "department_graph.ser";

        // Create shared and distinct Course objects
        Course sharedDSA = new Course("CS201", "Data Structures & Algorithms");
        Course sharedOS = new Course("CS301", "Operating Systems");
        Course aiCourse = new Course("CS401", "Artificial Intelligence");

        // Create Faculty members referencing the SAME Course instances
        Faculty f1 = new Faculty("F01", "Dr. Meera Nair");
        f1.assignCourse(sharedDSA);
        f1.assignCourse(sharedOS);

        Faculty f2 = new Faculty("F02", "Dr. Rajesh Kulkarni");
        f2.assignCourse(sharedDSA); // Same sharedDSA reference as f1
        f2.assignCourse(aiCourse);

        // Create Department graph
        Department cseDept = new Department("Computer Science & Engineering");
        cseDept.addFaculty(f1);
        cseDept.addFaculty(f2);

        // Serialize the complete Department object graph
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(filename))) {
            oos.writeObject(cseDept);
            System.out.println("Serialized complete Department object graph to " + filename);
        } catch (IOException e) {
            System.err.println("Serialization error: " + e.getMessage());
        }

        // Deserialize and display hierarchy + verify shared references using ==
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(filename))) {
            Department loadedDept = (Department) ois.readObject();

            System.out.println("\n=== Deserialized Department Hierarchy ===");
            System.out.println("Department: " + loadedDept.getDeptName());
            for (Faculty fac : loadedDept.getFacultyMembers()) {
                System.out.println("  Faculty: " + fac.getName());
                for (Course c : fac.getCourses()) {
                    System.out.println("    - Course: " + c + " [IdentityHash=" + System.identityHashCode(c) + "]");
                }
            }

            Course f1DSA = loadedDept.getFacultyMembers().get(0).getCourses().get(0);
            Course f2DSA = loadedDept.getFacultyMembers().get(1).getCourses().get(0);

            System.out.println("\n=== Reference Equality Verification (==) ===");
            System.out.println("f1's CS201 == f2's CS201 : " + (f1DSA == f2DSA));
            System.out.println("Shared object identity is preserved across the serialized graph!");

        } catch (IOException | ClassNotFoundException e) {
            System.err.println("Deserialization error: " + e.getMessage());
        }
    }
}
