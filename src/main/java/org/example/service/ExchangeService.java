package org.example.service;

import com.google.gson.Gson;
import com.google.gson.JsonSyntaxException;
import org.example.model.ExchangeResponse;

import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.util.Map;
import java.util.stream.Collectors;

public class ExchangeService {
    private static final String API_KEY = "3d2b5eed170fb98070dd19c9";
    private static final String BASE_URL = "https://v6.exchangerate-api.com/v6";

    private final HttpClient client = HttpClient.newHttpClient();
    private final Gson gson = new Gson();

    public ExchangeResponse fetchRates(String baseCurrency) throws IOException, InterruptedException {
        String url = String.format("%s/%s/latest/%s", BASE_URL, API_KEY, baseCurrency.toUpperCase());
        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(url))
                .GET()
                .build();

        HttpResponse<String> resp = client.send(request, HttpResponse.BodyHandlers.ofString());
        if (resp.statusCode() != 200) {
            throw new IOException("Erro HTTP: " + resp.statusCode());
        }

        try {
            return gson.fromJson(resp.body(), ExchangeResponse.class);
        } catch (JsonSyntaxException e) {
            throw new IOException("JSON inválido", e);
        }
    }

    public Map<String, Double> filterRates(Map<String, Double> allRates, String[] currencies) {
        return allRates.entrySet()
                .stream()
                .filter(e -> {
                    for (String c : currencies) {
                        if (e.getKey().equalsIgnoreCase(c.trim())) return true;
                    }
                    return false;
                })
                .collect(Collectors.toMap(Map.Entry::getKey, Map.Entry::getValue));
    }

    public double convert(double amount, double rate) {
        return amount * rate;
    }
}