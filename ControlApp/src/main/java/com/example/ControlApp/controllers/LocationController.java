package com.example.ControlApp.controllers;

import com.example.ControlApp.dto.LocationResponse;
import com.example.ControlApp.services.LocationService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/location")
public class LocationController {

    private final LocationService locationService;

    public LocationController(LocationService locationService) {
        this.locationService = locationService;
    }

    // Ebeveyn konum istiyor
    @PostMapping("/request/{childId}")
    public ResponseEntity<String> requestLocation(@PathVariable String childId) {
        // Burada çocuk cihazına "konum gönder" bildirimi gidecek
        locationService.sendLocationRequest(childId);
        return ResponseEntity.ok("Konum isteği gönderildi!");
    }

    // Çocuk konum gönderiyor
    @PostMapping("/update")
    public ResponseEntity<String> updateLocation(@RequestBody LocationResponse location) {
        locationService.saveLocation(location);
        return ResponseEntity.ok("Konum alındı!");
    }

    // Parent konumu alıyor
    @GetMapping("/{childId}")
    public ResponseEntity<LocationResponse> getLocation(@PathVariable String childId) {
        return ResponseEntity.ok(locationService.getLastLocation(childId));
    }
}

