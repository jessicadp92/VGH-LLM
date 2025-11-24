package org.example;

import java.io.FileWriter;
import java.io.IOException;

/**
 * CSVWriter
 * ---------
 * Utility class to save generated CSV content to a file.
 */
public class CSVWriter {

    /**
     * Saves CSV content to a file.
     *
     * @param filename   The output file name
     * @param csvContent The CSV text to save
     * @throws IOException If writing to file fails
     */
    public static void saveCSV(String filename, String csvContent) throws IOException {
        try (FileWriter writer = new FileWriter(filename)) {
            writer.write(csvContent);
        }
    }
}
