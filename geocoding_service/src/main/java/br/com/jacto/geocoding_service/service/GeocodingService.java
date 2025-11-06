package br.com.jacto.geocoding_service.service;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.util.UriComponentsBuilder;

import java.util.Arrays;
import java.util.List;
import java.util.Map;

@Service
public class GeocodingService {

    @Value("${geocoding.nominatim.url}")
    private String nominatimApiUrl;

    private final RestTemplate restTemplate;

    public GeocodingService(RestTemplate restTemplate) {
        this.restTemplate = restTemplate;
    }

    public String geocodeAddress(String address) {
        UriComponentsBuilder builder = UriComponentsBuilder.fromHttpUrl(nominatimApiUrl + "search")
                .queryParam("q", address)
                .queryParam("format", "json")
                .queryParam("limit", 1);

        List<Map<String, Object>> response = Arrays.asList(restTemplate.getForObject(builder.toUriString(), Map[].class));

        if (!response.isEmpty()) {
            Map<String, Object> result = response.get(0);
            return "Coordinates for " + address + ": [" + result.get("lat") + ", " + result.get("lon") + "]";
        } else {
            return "Could not find coordinates for " + address;
        }
    }

    public String reverseGeocodeCoordinates(double latitude, double longitude) {
        UriComponentsBuilder builder = UriComponentsBuilder.fromHttpUrl(nominatimApiUrl + "reverse")
                .queryParam("lat", latitude)
                .queryParam("lon", longitude)
                .queryParam("format", "json");

        Map<String, Object> response = restTemplate.getForObject(builder.toUriString(), Map.class);

        if (response != null && response.containsKey("address")) {
            Map<String, Object> address = (Map<String, Object>) response.get("address");
            return "Address for coordinates [" + latitude + ", " + longitude + "]: " + address.get("road") + ", " + address.get("city") + ", " + address.get("country");
        } else {
            return "Could not find address for coordinates [" + latitude + ", " + longitude + "]";
        }
    }
}
