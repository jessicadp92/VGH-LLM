package org.example;

import java.io.IOException;

/**
 * VGHGenerator
 * ------------
 * This class constructs a prompt and asks the LLM to generate
 * a Value Generalization Hierarchy (VGH) in CSV format.
 */
public class VGHGenerator {

    /**
     * Generates a VGH for geographic locations.
     *
     * @return CSV string containing place, region, country, continent
     * @throws IOException If the LLM request fails
     */
    public static String generateVGH() throws IOException {
        String prompt = """
                You are generating a large alphabetically ordered CSV dataset in multiple iterations (chunks).
                The exact total number of rows is unknown, and I will call you repeatedly until I decide to stop.
                
                Your task in each iteration:
                - Generate ONLY the next block of rows in strict alphabetical order (A → Z).
                - Use this CSV schema: place,region,country,continent
                - Do NOT repeat any row generated in previous iterations.
                - Do NOT invent variations of the same place; every place must be a real city, town, or village.
                - Produce only CSV output, without explanations or headers unless I explicitly ask for headers.
                - If you reach the end of all possible valid entries for the current alphabetical segment, output an empty result (0 rows).
                
                Rules for correctness:
                - The output must be strictly alphabetically ordered based on the “place” field.
                - Do not skip letters unless no real place matches them.
                - Each iteration must seamlessly continue from the last place I provided as “last_place”.
                - Generate a consistent chunk size (for example: 500 rows per iteration), unless fewer are available.
                - Never repeat a place that has already been used.
                - If no more items exist alphabetically after the given last_place, output an empty CSV result.
                
                Geographic data accuracy rules:
                - Regions, countries, and continents MUST be real.
                - If a valid “region” cannot be determined for a place, do NOT invent one — use "-" instead.
                - Do not approximate or guess geopolitical subdivisions unless they are confirmed real.
                
                Input I will provide each time:
                - last_place: the last generated place (for example: "Zurich"). If I provide an empty string, start from the beginning ("A").
                
                Your mission:
                Given the value of “last_place” that I will pass you at runtime, generate the next alphabetical chunk of places in CSV format only.
                
                IMPORTANT:
                - Output must contain *only* CSV rows.
                - No prose, no comments, no extra text.
        """;

        // Call Ollama model (choose the model you have installed)
        return LLMConnectorOllama.askModel("llama3", prompt);
    }
}
