package org.example;

/**
 * Main
 * ----
 * Example program to generate a VGH CSV using Ollama.
 */
public class Main {
    public static void main(String[] args) {
        try {
            // Generate the VGH CSV
            String vghCsv = VGHGenerator.generateVGH();

            // Save to file
            CSVWriter.saveCSV("vgh_locations.csv", vghCsv);

            System.out.println("✅ VGH generated and saved as vgh_locations.csv");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
