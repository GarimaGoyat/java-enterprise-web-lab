import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Arrays;
import java.util.List;

public class Experiment2_LogAnalyzer {

    // Helper method to generate a sample application log file for testing
    public static void createSampleLogFile(String logFilePath) {
        List<String> sampleLogs = Arrays.asList(
                "2026-11-29 10:00:01 [INFO] Application started successfully.",
                "2026-11-29 10:01:15 [INFO] User 'admin' logged in.",
                "2026-11-29 10:03:42 [WARNING] High memory usage detected (82%).",
                "2026-11-29 10:05:10 [ERROR] Database connection timeout on primary node.",
                "2026-11-29 10:06:00 [INFO] Retrying database connection...",
                "2026-11-29 10:06:05 [INFO] Connected to secondary database node.",
                "2026-11-29 10:09:22 [WARNING] Deprecated API endpoint '/v1/orders' accessed.",
                "2026-11-29 10:12:47 [ERROR] NullPointerException in PaymentService.process()"
        );

        try (BufferedWriter writer = new BufferedWriter(new FileWriter(logFilePath))) {
            for (String line : sampleLogs) {
                writer.write(line);
                writer.newLine();
            }
            System.out.println("Sample log file generated: " + logFilePath);
        } catch (IOException e) {
            System.err.println("Error creating sample log file: " + e.getMessage());
        }
    }

    // Reads log file with BufferedReader, filters ERROR/WARNING lines, and writes summary with BufferedWriter
    public static void analyzeLogFile(String inputLogPath, String filteredOutputPath) {
        int totalEntries = 0;
        int errorCount = 0;
        int warningCount = 0;

        try (BufferedReader reader = new BufferedReader(new FileReader(inputLogPath));
             BufferedWriter writer = new BufferedWriter(new FileWriter(filteredOutputPath))) {

            writer.write("=== FILTERED LOG REPORT (ERROR & WARNING ENTRIES) ===");
            writer.newLine();
            writer.newLine();

            String line;
            while ((line = reader.readLine()) != null) {
                if (line.trim().isEmpty()) {
                    continue;
                }
                totalEntries++;

                boolean hasError = line.contains("ERROR");
                boolean hasWarning = line.contains("WARNING");

                if (hasError) {
                    errorCount++;
                }
                if (hasWarning) {
                    warningCount++;
                }

                if (hasError || hasWarning) {
                    writer.write(line);
                    writer.newLine();
                }
            }

            writer.newLine();
            writer.write("=== SUMMARY ===");
            writer.newLine();
            writer.write("Total Log Entries Processed : " + totalEntries);
            writer.newLine();
            writer.write("Total ERROR Entries         : " + errorCount);
            writer.newLine();
            writer.write("Total WARNING Entries       : " + warningCount);
            writer.newLine();

            System.out.println("\n--- Log Analysis Complete ---");
            System.out.println("Total Log Entries : " + totalEntries);
            System.out.println("ERROR Count       : " + errorCount);
            System.out.println("WARNING Count     : " + warningCount);
            System.out.println("Filtered results saved to: " + filteredOutputPath);

        } catch (IOException e) {
            System.err.println("Error processing log file: " + e.getMessage());
        }
    }

    public static void main(String[] args) {
        String inputLogFile = "application.log";
        String outputFilteredFile = "filtered_alerts.log";

        createSampleLogFile(inputLogFile);
        analyzeLogFile(inputLogFile, outputFilteredFile);
    }
}
