package com.algoonity.superstore.persistence;

import com.algoonity.superstore.model.SuperstoreData;
import com.algoonity.superstore.service.LogService;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.SerializationFeature;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;

public class PersistenceService {
    private static final String DATA_DIR = "data";
    private static final String DATA_FILE = DATA_DIR + "/superstore_data.json";
    private static final String TEMP_FILE = DATA_DIR + "/superstore_data.json.tmp";
    private final ObjectMapper objectMapper;

    public PersistenceService() {
        this.objectMapper = new ObjectMapper();
        // Configure ObjectMapper for pretty printing and Java 8 Date/Time API support
        this.objectMapper.enable(SerializationFeature.INDENT_OUTPUT);
        this.objectMapper.disable(SerializationFeature.WRITE_DATES_AS_TIMESTAMPS);
        this.objectMapper.registerModule(new JavaTimeModule());
    }

    /**
     * Atomically saves the entire SuperstoreData object to a JSON file.
     * It writes to a temporary file first, then renames it to the final file.
     * @param data The SuperstoreData object to save.
     */
    public void saveAll(SuperstoreData data) {
        try {
            // 1. Ensure data directory exists
            Files.createDirectories(Paths.get(DATA_DIR));

            // 2. Write to temporary file
            File tempFile = new File(TEMP_FILE);
            objectMapper.writeValue(tempFile, data);

            // 3. Atomically rename temporary file to final file
            Path source = Paths.get(TEMP_FILE);
            Path target = Paths.get(DATA_FILE);
            Files.move(source, target, StandardCopyOption.REPLACE_EXISTING, StandardCopyOption.ATOMIC_MOVE);

        } catch (IOException e) {
            LogService.logException(e, "Error saving SuperstoreData to file.");
            // Re-throw as unchecked exception to be handled by service layer
            throw new RuntimeException("Failed to save data persistently.", e);
        }
    }

    /**
     * Loads the SuperstoreData object from the JSON file.
     * If the file does not exist, it returns a new, empty SuperstoreData object.
     * @return The loaded SuperstoreData object.
     */
    public SuperstoreData loadAll() {
        File dataFile = new File(DATA_FILE);
        if (!dataFile.exists()) {
            System.out.println("Data file not found. Starting with empty dataset.");
            return new SuperstoreData();
        }

        try {
            return objectMapper.readValue(dataFile, SuperstoreData.class);
        } catch (IOException e) {
            LogService.logException(e, "Error loading SuperstoreData from file. Returning empty data.");
            // In case of corruption, return empty data to allow the app to start
            return new SuperstoreData();
        }
    }
}
