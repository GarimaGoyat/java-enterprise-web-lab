import java.io.*;

class Patient implements Serializable {
    private static final long serialVersionUID = 1L;

    private String patientId;
    private String name;
    private String ailment;
    private Doctor assignedDoctor; // Circular reference back to Doctor

    public Patient(String patientId, String name, String ailment) {
        this.patientId = patientId;
        this.name = name;
        this.ailment = ailment;
    }

    public void setAssignedDoctor(Doctor assignedDoctor) {
        this.assignedDoctor = assignedDoctor;
    }

    public Doctor getAssignedDoctor() {
        return assignedDoctor;
    }

    public String getName() {
        return name;
    }

    @Override
    public String toString() {
        return "Patient [ID=" + patientId + ", Name=" + name + ", Ailment=" + ailment
                + ", Doctor=" + (assignedDoctor != null ? assignedDoctor.getName() : "None") + "]";
    }
}

class Doctor implements Serializable {
    private static final long serialVersionUID = 1L;

    private String doctorId;
    private String name;
    private String specialization;
    private Patient assignedPatient; // Circular reference to Patient

    public Doctor(String doctorId, String name, String specialization) {
        this.doctorId = doctorId;
        this.name = name;
        this.specialization = specialization;
    }

    public void setAssignedPatient(Patient assignedPatient) {
        this.assignedPatient = assignedPatient;
    }

    public Patient getAssignedPatient() {
        return assignedPatient;
    }

    public String getName() {
        return name;
    }

    // Custom Serialization using writeObject()
    private void writeObject(ObjectOutputStream oos) throws IOException {
        System.out.println("[Custom writeObject] Serializing Doctor: " + name);
        oos.defaultWriteObject(); // Serializes Doctor fields and handles circular graph reference
    }

    // Custom Deserialization using readObject()
    private void readObject(ObjectInputStream ois) throws IOException, ClassNotFoundException {
        ois.defaultReadObject(); // Restores Doctor fields and circular Patient reference
        // Explicitly ensure mutual back-reference consistency
        if (this.assignedPatient != null && this.assignedPatient.getAssignedDoctor() == null) {
            this.assignedPatient.setAssignedDoctor(this);
        }
        System.out.println("[Custom readObject] Deserialized Doctor and verified circular link for: " + name);
    }

    @Override
    public String toString() {
        return "Doctor [ID=" + doctorId + ", Name=" + name + ", Specialization=" + specialization
                + ", Patient=" + (assignedPatient != null ? assignedPatient.getName() : "None") + "]";
    }
}

public class Q5_CircularReferenceCustomSerialization {
    public static void main(String[] args) {
        String filename = "doctor_patient_circular.ser";

        // Create Doctor and Patient with circular references
        Doctor doc = new Doctor("D-501", "Dr. Kavita Menon", "Cardiology");
        Patient pat = new Patient("P-901", "Arjun Kapoor", "Hypertension");

        doc.setAssignedPatient(pat);
        pat.setAssignedDoctor(doc);

        System.out.println("Before Serialization:");
        System.out.println("  " + doc);
        System.out.println("  " + pat);
        System.out.println("  Circular check (doc.getAssignedPatient().getAssignedDoctor() == doc): "
                + (doc.getAssignedPatient().getAssignedDoctor() == doc));

        // Serialize Doctor object (which pulls in Patient via circular reference)
        System.out.println();
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(filename))) {
            oos.writeObject(doc);
        } catch (IOException e) {
            System.err.println("Serialization error: " + e.getMessage());
        }

        // Deserialize Doctor object and verify circular relationship
        System.out.println();
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(filename))) {
            Doctor restoredDoc = (Doctor) ois.readObject();
            Patient restoredPat = restoredDoc.getAssignedPatient();

            System.out.println("\nAfter Deserialization:");
            System.out.println("  " + restoredDoc);
            System.out.println("  " + restoredPat);
            System.out.println("  Circular check (restoredDoc.getAssignedPatient().getAssignedDoctor() == restoredDoc): "
                    + (restoredPat.getAssignedDoctor() == restoredDoc));
        } catch (IOException | ClassNotFoundException e) {
            System.err.println("Deserialization error: " + e.getMessage());
        }
    }
}
