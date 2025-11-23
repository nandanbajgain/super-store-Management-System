package com.algoonity.superstore.service;

import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class LogService {
    private static final String LOG_FILE_PATH = "error.log";
    private static final DateTimeFormatter FORMATTER = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");

    /**
     * Logs an exception with a timestamp and context to the global error.log file.
     * The log is appended to the file.
     * @param e The exception to log.
     * @param context A brief description of the context where the exception occurred.
     */
    public static void logException(Exception e, String context) {
        try (FileWriter fw = new FileWriter(LOG_FILE_PATH, true);
             PrintWriter pw = new PrintWriter(fw)) {

            String timestamp = LocalDateTime.now().format(FORMATTER);
            pw.println("==================================================");
            pw.printf("Timestamp: %s%n", timestamp);
            pw.printf("Context: %s%n", context);
            pw.printf("Exception: %s%n", e.getClass().getName());
            pw.printf("Message: %s%n", e.getMessage());
            e.printStackTrace(pw);
            pw.println("==================================================");

        } catch (IOException ioException) {
            System.err.println("FATAL: Could not write to log file: " + ioException.getMessage());
        }
    }
}
