package org.example;

import okhttp3.*;
import org.json.JSONObject;
import java.io.IOException;

/**
 * LLMConnectorOllama
 * ------------------
 * This class handles the communication with a local Ollama LLM server.
 * It sends a prompt to the model and returns the generated response.
 */
public class LLMConnectorOllama {
    private static final String API_URL = "http://localhost:11434/api/generate";
    private static final OkHttpClient client = new OkHttpClient();

    /**
     * Sends a prompt to Ollama and returns the response text.
     *
     * @param model  The Ollama model to use (e.g., "llama3")
     * @param prompt The text prompt to send
     * @return The generated text from the model
     * @throws IOException If the request fails
     */
    public static String askModel(String model, String prompt) throws IOException {
        JSONObject json = new JSONObject();
        json.put("model", model);
        json.put("prompt", prompt);
        json.put("stream", false);

        RequestBody body = RequestBody.create(json.toString(), MediaType.parse("application/json"));
        Request request = new Request.Builder()
                .url(API_URL)
                .post(body)
                .build();

        try (Response response = client.newCall(request).execute()) {
            if (!response.isSuccessful()) {
                throw new IOException("HTTP error: " + response);
            }
            JSONObject res = new JSONObject(response.body().string());
            return res.getString("response");
        }
    }
}
