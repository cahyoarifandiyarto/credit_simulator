package id.co.bcadigital.service;

import id.co.bcadigital.model.VehicleLoanSimulation;
import id.co.bcadigital.util.JsonParser;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.time.Duration;
import java.util.Optional;

public class ApiService {
    
    private static final String API_BASE_URL = "https://credit-simulator.free.beeceptor.com";
    private static final Duration CONNECT_TIMEOUT = Duration.ofSeconds(10);
    private static final Duration REQUEST_TIMEOUT = Duration.ofSeconds(30);
    
    private final HttpClient httpClient;
    
    public ApiService() {
        this.httpClient = HttpClient.newBuilder()
                .connectTimeout(CONNECT_TIMEOUT)
                .build();
    }
    
    public ApiService(HttpClient httpClient) {
        this.httpClient = httpClient != null ? httpClient : 
                HttpClient.newBuilder().connectTimeout(CONNECT_TIMEOUT).build();
    }
    
    public Optional<VehicleLoanSimulation> loadExistingSimulation() {
        try {
            HttpRequest request = HttpRequest.newBuilder()
                    .uri(URI.create(API_BASE_URL + "/loadExisting"))
                    .timeout(REQUEST_TIMEOUT)
                    .GET()
                    .build();
            
            HttpResponse<String> response = httpClient.send(request, HttpResponse.BodyHandlers.ofString());
            
            if (response.statusCode() == 200) {
                String responseBody = response.body();
                if (responseBody != null && !responseBody.trim().isEmpty()) {
                    VehicleLoanSimulation simulation = JsonParser.parseVehicleLoanSimulation(responseBody);
                    return Optional.of(simulation);
                }
            }
            
            return Optional.empty();
            
        } catch (Exception e) {
            throw new ApiException("Failed to load existing simulation from API", e);
        }
    }
    
    public static class ApiException extends RuntimeException {
        public ApiException(String message, Throwable cause) {
            super(message, cause);
        }
        
        public ApiException(String message) {
            super(message);
        }
    }
}