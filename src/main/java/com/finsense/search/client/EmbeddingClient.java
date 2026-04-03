package com.finsense.search.client;

import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;

import java.util.Map;

@Component
public class EmbeddingClient {

    private final RestTemplate restTemplate = new RestTemplate();

    public double[] embed(String text) {
        String url = "http://localhost:8001/embed";

        Map<String, String> request = Map.of("text", text);

        Map response = restTemplate.postForObject(url, request, Map.class);

        var list = (java.util.List<Double>) response.get("embedding");

        return list.stream().mapToDouble(Double::doubleValue).toArray();
    }
}