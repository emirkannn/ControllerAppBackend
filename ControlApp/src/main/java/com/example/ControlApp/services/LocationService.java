package com.example.ControlApp.services;

import com.example.ControlApp.dto.LocationResponse;
import org.springframework.stereotype.Service;

import java.util.concurrent.ConcurrentHashMap;

@Service
public class LocationService {

    // Çocukların son konumlarını tutmak için (key = childId, value = LocationResponse)
    private final ConcurrentHashMap<String, LocationResponse> locationStorage = new ConcurrentHashMap<>();

    // Ebeveyn konum istiyor (şimdilik sadece log atıyoruz)
    public void sendLocationRequest(String childId) {
        // TODO: ileride push notification ya da websocket ile çocuğa istek atılacak
        System.out.println("Konum isteği gönderildi: " + childId);
    }

    // Çocuk konum gönderiyor
    public void saveLocation(LocationResponse location) {
        locationStorage.put(location.getChildId(), location);
        System.out.println("Konum kaydedildi: " + location.getChildId() +
                " -> " + location.getLatitude() + "," + location.getLongitude());
    }

    // Son konumu getir
    public LocationResponse getLastLocation(String childId) {
        return locationStorage.getOrDefault(childId, null);
    }
}
