package br.com.jacto.geocoding_service.controller;

import br.com.jacto.geocoding_service.service.GeocodingService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/geocoding")
public class GeocodingController {

    private final GeocodingService geocodingService;

    public GeocodingController(GeocodingService geocodingService) {
        this.geocodingService = geocodingService;
    }

    @GetMapping("/geocode")
    public String geocode(@RequestParam("address") String address) {
        return geocodingService.geocodeAddress(address);
    }

    @GetMapping("/reverse-geocode")
    public String reverseGeocode(@RequestParam("latitude") double latitude,
                                 @RequestParam("longitude") double longitude) {
        return geocodingService.reverseGeocodeCoordinates(latitude, longitude);
    }
}
