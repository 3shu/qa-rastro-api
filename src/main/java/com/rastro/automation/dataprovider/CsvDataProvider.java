package com.rastro.automation.dataprovider;

import com.opencsv.CSVReader;
import com.opencsv.exceptions.CsvException;
import lombok.extern.slf4j.Slf4j;

import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.*;

/**
 * CSV data provider for reading test data from CSV files
 * Implements Single Responsibility Principle
 */
@Slf4j
public class CsvDataProvider {

    /**
     * Read CSV file and return as list of maps
     */
    public static List<Map<String, String>> readCsvData(String fileName) {
        List<Map<String, String>> data = new ArrayList<>();
        String filePath = "testdata/" + fileName;

        try (InputStream inputStream = CsvDataProvider.class.getClassLoader().getResourceAsStream(filePath)) {
            if (inputStream == null) {
                log.warn("CSV file not found: {}", filePath);
                return data;
            }

            try (CSVReader reader = new CSVReader(new InputStreamReader(inputStream))) {
                List<String[]> records = reader.readAll();
                
                if (records.isEmpty()) {
                    log.warn("CSV file is empty: {}", filePath);
                    return data;
                }

                // First row is header
                String[] headers = records.get(0);
                
                // Process data rows
                for (int i = 1; i < records.size(); i++) {
                    String[] row = records.get(i);
                    Map<String, String> rowData = new HashMap<>();
                    
                    for (int j = 0; j < headers.length && j < row.length; j++) {
                        rowData.put(headers[j], row[j]);
                    }
                    
                    data.add(rowData);
                }
                
                log.info("Successfully read {} rows from {}", data.size(), filePath);
            }
        } catch (IOException | CsvException e) {
            log.error("Error reading CSV file: {}", filePath, e);
        }

        return data;
    }

    /**
     * Get specific scenario data from CSV
     */
    public static Map<String, String> getScenarioData(String fileName, String scenarioName) {
        List<Map<String, String>> allData = readCsvData(fileName);
        
        return allData.stream()
                .filter(row -> scenarioName.equals(row.get("scenario")))
                .findFirst()
                .orElseGet(() -> {
                    log.warn("Scenario '{}' not found in {}", scenarioName, fileName);
                    return new HashMap<>();
                });
    }

    /**
     * Get all scenarios of a specific type
     */
    public static List<Map<String, String>> getScenariosByType(String fileName, String type) {
        List<Map<String, String>> allData = readCsvData(fileName);
        List<Map<String, String>> filtered = new ArrayList<>();
        
        for (Map<String, String> row : allData) {
            String description = row.getOrDefault("description", "");
            if (description.toLowerCase().contains(type.toLowerCase())) {
                filtered.add(row);
            }
        }
        
        return filtered;
    }
}
