package com.mycompany.car.repair.pi.api;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.DeserializationFeature;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;

import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.time.Duration;

public class ApiClient {
    protected static final String BASE_URL = "http://localhost:9081";
    protected final HttpClient httpClient;
    protected final ObjectMapper objectMapper;

    public ApiClient() {
        this.httpClient = HttpClient.newBuilder().connectTimeout(Duration.ofSeconds(8)).build();
        this.objectMapper = new ObjectMapper();
        this.objectMapper.registerModule(new JavaTimeModule());
        this.objectMapper.configure(DeserializationFeature.FAIL_ON_UNKNOWN_PROPERTIES, false);
    }

    protected String get(String path) throws IOException, InterruptedException {
        HttpRequest request = base(path).GET().build();
        return send(request);
    }

    protected String post(String path, Object body) throws IOException, InterruptedException {
        String json = objectMapper.writeValueAsString(body);
        HttpRequest request = base(path).POST(HttpRequest.BodyPublishers.ofString(json)).build();
        return send(request);
    }

    protected String put(String path, Object body) throws IOException, InterruptedException {
        String json = objectMapper.writeValueAsString(body);
        HttpRequest request = base(path).PUT(HttpRequest.BodyPublishers.ofString(json)).build();
        return send(request);
    }

    protected String patch(String path) throws IOException, InterruptedException {
        HttpRequest request = base(path).method("PATCH", HttpRequest.BodyPublishers.noBody()).build();
        return send(request);
    }

    protected String delete(String path) throws IOException, InterruptedException {
        HttpRequest request = base(path).DELETE().build();
        return send(request);
    }

    protected <T> T read(String json, TypeReference<T> type) throws IOException {
        return objectMapper.readValue(json, type);
    }

    private HttpRequest.Builder base(String path) {
        return HttpRequest.newBuilder()
                .uri(URI.create(BASE_URL + path))
                .timeout(Duration.ofSeconds(20))
                .header("Content-Type", "application/json")
                .header("Accept", "application/json");
    }

    private String send(HttpRequest request) throws IOException, InterruptedException {
        HttpResponse<String> response = httpClient.send(request, HttpResponse.BodyHandlers.ofString());
        if (response.statusCode() < 200 || response.statusCode() >= 300) {
            String body = response.body() == null || response.body().isBlank() ? "Sem detalhes" : response.body();
            throw new IOException("Erro HTTP " + response.statusCode() + ": " + body);
        }
        return response.body();
    }
}
