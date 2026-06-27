package com.asesoria.taxassistant.service;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.node.ArrayNode;
import com.fasterxml.jackson.databind.node.ObjectNode;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.time.Duration;

/**
 * Calls the Anthropic Messages API using the JDK's built-in HttpClient (no extra
 * dependency) and Jackson (provided by spring-boot-starter-web) for JSON.
 * The API key comes from the ANTHROPIC_API_KEY environment variable.
 */
@Service
public class ClaudeService {

    private static final String API_URL = "https://api.anthropic.com/v1/messages";

    private final String apiKey;
    private final String model;
    private final HttpClient http = HttpClient.newHttpClient();
    private final ObjectMapper mapper = new ObjectMapper();

    public ClaudeService(@Value("${anthropic.api-key}") String apiKey,
                         @Value("${anthropic.model}") String model) {
        this.apiKey = apiKey;
        this.model = model;
    }

    public String ask(String question, String language) throws Exception {
        if (apiKey == null || apiKey.isBlank()) {
            throw new IllegalStateException("ANTHROPIC_API_KEY not configured");
        }
        String langName = switch (language == null ? "es" : language) {
            case "nl" -> "Nederlands";
            case "en" -> "English";
            default   -> "español";
        };
        String system = "Eres un asesor fiscal en España que ayuda a clientes neerlandeses. "
                + "Responde de forma clara y práctica en " + langName + ". "
                + "Si no estás seguro de una cifra o norma concreta, dilo y recomienda verificarla. "
                + "No des asesoramiento vinculante; ofrece orientación general.";

        ObjectNode body = mapper.createObjectNode();
        body.put("model", model);
        body.put("max_tokens", 600);
        body.put("system", system);
        ArrayNode messages = body.putArray("messages");
        ObjectNode userMsg = messages.addObject();
        userMsg.put("role", "user");
        userMsg.put("content", question);

        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(API_URL))
                .timeout(Duration.ofSeconds(60))
                .header("content-type", "application/json")
                .header("x-api-key", apiKey)
                .header("anthropic-version", "2023-06-01")
                .POST(HttpRequest.BodyPublishers.ofString(mapper.writeValueAsString(body)))
                .build();

        HttpResponse<String> response = http.send(request, HttpResponse.BodyHandlers.ofString());
        if (response.statusCode() / 100 != 2) {
            throw new RuntimeException("Anthropic API error " + response.statusCode() + ": " + response.body());
        }

        JsonNode root = mapper.readTree(response.body());
        JsonNode content = root.path("content");
        StringBuilder sb = new StringBuilder();
        if (content.isArray()) {
            for (JsonNode block : content) {
                if ("text".equals(block.path("type").asText())) {
                    sb.append(block.path("text").asText());
                }
            }
        }
        return sb.toString().trim();
    }
}
