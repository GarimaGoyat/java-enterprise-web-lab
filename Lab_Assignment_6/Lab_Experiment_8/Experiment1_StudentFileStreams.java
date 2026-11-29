import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Arrays;
import java.util.List;

public class Experiment1_StudentFileStreams {

    // Character Streams: Write student records to a text file
    public static void writeStudentRecords(String textFilePath, List<String> records) {
        FileWriter writer = null;
        try {
            writer = new FileWriter(textFilePath);
            for (String record : records) {
                writer.write(record + System.lineSeparator());
            }
            System.out.println("Successfully wrote student records to: " + textFilePath);
        } catch (IOException e) {
            System.err.println("Error writing student records: " + e.getMessage());
        } finally {
            if (writer != null) {
                try {
                    writer.close();
                } catch (IOException e) {
                    System.err.println("Error closing FileWriter: " + e.getMessage());
                }
            }
        }
    }

    // Character Streams: Read student records from a text file
    public static void readStudentRecords(String textFilePath) {
        FileReader reader = null;
        try {
            reader = new FileReader(textFilePath);
            System.out.println("\n--- Reading Student Records (" + textFilePath + ") ---");
            int ch;
            while ((ch = reader.read()) != -1) {
                System.out.print((char) ch);
            }
        } catch (IOException e) {
            System.err.println("Error reading student records: " + e.getMessage());
        } finally {
            if (reader != null) {
                try {
                    reader.close();
                } catch (IOException e) {
                    System.err.println("Error closing FileReader: " + e.getMessage());
                }
            }
        }
    }

    // Byte Streams: Create a sample binary file (e.g., student ID card / raw byte data)
    public static void createSampleBinaryFile(String binaryFilePath) {
        try (FileOutputStream fos = new FileOutputStream(binaryFilePath)) {
            byte[] headerAndData = {
                0x53, 0x54, 0x55, 0x44, // "STUD" magic bytes
                0x00, 0x01, 0x02, 0x03,
                0x10, 0x20, 0x30, 0x40
            };
            fos.write(headerAndData);
            System.out.println("\nCreated sample binary file: " + binaryFilePath);
        } catch (IOException e) {
            System.err.println("Error creating sample binary file: " + e.getMessage());
        }
    }

    // Byte Streams: Copy binary file using FileInputStream and FileOutputStream
    public static void copyBinaryFile(String sourcePath, String destPath) {
        FileInputStream fis = null;
        FileOutputStream fos = null;
        try {
            fis = new FileInputStream(sourcePath);
            fos = new FileOutputStream(destPath);

            byte[] buffer = new byte[1024];
            int bytesRead;
            int totalBytes = 0;

            while ((bytesRead = fis.read(buffer)) != -1) {
                fos.write(buffer, 0, bytesRead);
                totalBytes += bytesRead;
            }
            System.out.println("Copied binary file from '" + sourcePath + "' to '" + destPath
                    + "' (" + totalBytes + " bytes).");
        } catch (IOException e) {
            System.err.println("Error copying binary file: " + e.getMessage());
        } finally {
            if (fis != null) {
                try {
                    fis.close();
                } catch (IOException e) {
                    System.err.println("Error closing FileInputStream: " + e.getMessage());
                }
            }
            if (fos != null) {
                try {
                    fos.close();
                } catch (IOException e) {
                    System.err.println("Error closing FileOutputStream: " + e.getMessage());
                }
            }
        }
    }

    public static void main(String[] args) {
        String studentTextFile = "students.txt";
        String sourceBinaryFile = "student_photo.bin";
        String copiedBinaryFile = "student_photo_backup.bin";

        List<String> studentRecords = Arrays.asList(
                "ID: 101 | Name: Garima Goyat | Branch: CSE | CGPA: 9.2",
                "ID: 102 | Name: Aarav Sharma | Branch: ECE | CGPA: 8.7",
                "ID: 103 | Name: Diya Verma   | Branch: COE | CGPA: 9.0"
        );

        // 1. Character stream operations
        writeStudentRecords(studentTextFile, studentRecords);
        readStudentRecords(studentTextFile);

        // 2. Byte stream operations
        createSampleBinaryFile(sourceBinaryFile);
        copyBinaryFile(sourceBinaryFile, copiedBinaryFile);
    }
}
