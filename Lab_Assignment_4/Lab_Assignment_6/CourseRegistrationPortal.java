import java.util.*;

class Course {
    private String courseCode;
    private String courseName;
    private int maxCapacity;
    private HashSet<String> enrolledStudents;
    private ArrayList<String> prerequisites;
    private LinkedList<String> waitlist;

    public Course(String courseCode, String courseName, int maxCapacity, List<String> prerequisites) {
        this.courseCode = courseCode;
        this.courseName = courseName;
        this.maxCapacity = maxCapacity;
        this.enrolledStudents = new HashSet<>();
        this.prerequisites = new ArrayList<>(prerequisites != null ? prerequisites : Collections.emptyList());
        this.waitlist = new LinkedList<>();
    }

    public String getCourseCode() {
        return courseCode;
    }

    public String getCourseName() {
        return courseName;
    }

    public int getMaxCapacity() {
        return maxCapacity;
    }

    public HashSet<String> getEnrolledStudents() {
        return enrolledStudents;
    }

    public ArrayList<String> getPrerequisites() {
        return prerequisites;
    }

    public LinkedList<String> getWaitlist() {
        return waitlist;
    }

    @Override
    public String toString() {
        return String.format("[%s] %s | Enrolled: %d/%d | Prerequisites: %s | Waitlist: %s",
                courseCode, courseName, enrolledStudents.size(), maxCapacity, prerequisites, waitlist);
    }
}

public class CourseRegistrationPortal {
    private HashMap<String, Course> courseCatalog;
    // Tracks completed courses per student ID for prerequisite verification
    private HashMap<String, Set<String>> studentCompletedCourses;

    public CourseRegistrationPortal() {
        this.courseCatalog = new HashMap<>();
        this.studentCompletedCourses = new HashMap<>();
    }

    public void addCourse(Course course) {
        courseCatalog.put(course.getCourseCode(), course);
        System.out.println("Added course: " + course.getCourseCode() + " - " + course.getCourseName());
    }

    public void recordCompletedCourse(String studentId, String courseCode) {
        studentCompletedCourses.computeIfAbsent(studentId, k -> new HashSet<>()).add(courseCode);
    }

    public boolean registerStudent(String studentId, String courseCode) {
        Course course = courseCatalog.get(courseCode);
        if (course == null) {
            System.out.println("Error: Course " + courseCode + " does not exist.");
            return false;
        }

        // Check if already enrolled or waitlisted
        if (course.getEnrolledStudents().contains(studentId)) {
            System.out.println("Student " + studentId + " is already enrolled in " + courseCode + ".");
            return false;
        }
        if (course.getWaitlist().contains(studentId)) {
            System.out.println("Student " + studentId + " is already on the waitlist for " + courseCode + ".");
            return false;
        }

        // Check ordered prerequisites
        Set<String> completed = studentCompletedCourses.getOrDefault(studentId, Collections.emptySet());
        for (String prereq : course.getPrerequisites()) {
            if (!completed.contains(prereq)) {
                System.out.println("Registration denied for " + studentId + " in " + courseCode
                        + ": Missing prerequisite " + prereq + ".");
                return false;
            }
        }

        // Capacity check & Waitlist management
        if (course.getEnrolledStudents().size() < course.getMaxCapacity()) {
            course.getEnrolledStudents().add(studentId);
            System.out.println("Success: Student " + studentId + " enrolled in " + courseCode + ".");
            return true;
        } else {
            course.getWaitlist().addLast(studentId);
            System.out.println("Course " + courseCode + " is full. Student " + studentId
                    + " added to waitlist at position #" + course.getWaitlist().size() + ".");
            return false;
        }
    }

    public void dropStudent(String studentId, String courseCode) {
        Course course = courseCatalog.get(courseCode);
        if (course == null) {
            System.out.println("Error: Course " + courseCode + " does not exist.");
            return;
        }

        if (course.getEnrolledStudents().remove(studentId)) {
            System.out.println("Student " + studentId + " dropped from " + courseCode + ".");
            // Automated waitlist promotion (FIFO)
            if (!course.getWaitlist().isEmpty()) {
                String promotedStudent = course.getWaitlist().removeFirst();
                course.getEnrolledStudents().add(promotedStudent);
                System.out.println("Waitlist Promotion: Student " + promotedStudent
                        + " has been automatically enrolled in " + courseCode + ".");
            }
        } else if (course.getWaitlist().remove(studentId)) {
            System.out.println("Student " + studentId + " removed from waitlist of " + courseCode + ".");
        } else {
            System.out.println("Student " + studentId + " was not found in " + courseCode + ".");
        }
    }

    public void displayCourseStatus(String courseCode) {
        Course course = courseCatalog.get(courseCode);
        if (course != null) {
            System.out.println(course);
            System.out.println("   Enrolled IDs: " + course.getEnrolledStudents());
        } else {
            System.out.println("Course " + courseCode + " not found.");
        }
    }

    public static void main(String[] args) {
        CourseRegistrationPortal portal = new CourseRegistrationPortal();

        // Setup courses
        Course cs101 = new Course("CS101", "Introduction to Programming", 2, Collections.emptyList());
        Course cs201 = new Course("CS201", "Data Structures & Algorithms", 2, Arrays.asList("CS101"));
        Course cs301 = new Course("CS301", "Operating Systems", 2, Arrays.asList("CS101", "CS201"));

        portal.addCourse(cs101);
        portal.addCourse(cs201);
        portal.addCourse(cs301);
        System.out.println();

        // Record completed prerequisites
        portal.recordCompletedCourse("S01", "CS101");
        portal.recordCompletedCourse("S02", "CS101");
        portal.recordCompletedCourse("S03", "CS101");
        portal.recordCompletedCourse("S04", "CS101");
        portal.recordCompletedCourse("S01", "CS201");

        // Test registrations with prerequisite & capacity checks
        portal.registerStudent("S05", "CS201"); // Fails prerequisite check
        portal.registerStudent("S01", "CS201"); // Enrolled (1/2)
        portal.registerStudent("S02", "CS201"); // Enrolled (2/2)
        portal.registerStudent("S03", "CS201"); // Waitlisted #1
        portal.registerStudent("S04", "CS201"); // Waitlisted #2
        portal.registerStudent("S01", "CS301"); // Enrolled in CS301

        System.out.println("\n--- Status Before Drop ---");
        portal.displayCourseStatus("CS201");

        // Drop an enrolled student to trigger automated waitlist promotion
        System.out.println("\n--- Dropping S01 from CS201 ---");
        portal.dropStudent("S01", "CS201");

        System.out.println("\n--- Status After Drop ---");
        portal.displayCourseStatus("CS201");
    }
}
