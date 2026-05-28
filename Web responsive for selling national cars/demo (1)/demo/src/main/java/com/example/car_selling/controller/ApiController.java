package com.example.car_selling.controller;

import com.example.car_selling.model.User;
import com.example.car_selling.model.Vehicle;
import com.example.car_selling.service.FavoriteService;
import com.example.car_selling.service.UserService;
import com.example.car_selling.service.VehicleService;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

@RestController
@RequestMapping("/api")
public class ApiController {

    private final FavoriteService favoriteService;
    private final UserService userService;
    private final VehicleService vehicleService;

    public ApiController(FavoriteService favoriteService, UserService userService, VehicleService vehicleService) {
        this.favoriteService = favoriteService;
        this.userService = userService;
        this.vehicleService = vehicleService;
    }

    @PostMapping("/favorites/toggle/{vehicleId}")
    public ResponseEntity<Map<String, Object>> toggleFavorite(
            @PathVariable("vehicleId") Long vehicleId,
            Authentication authentication) {

        Map<String, Object> response = new HashMap<>();

        if (authentication == null) {
            response.put("status", "error");
            response.put("message", "Please login to add favorites");
            return ResponseEntity.status(401).body(response);
        }

        Optional<User> userOpt = userService.findByEmail(authentication.getName());
        Optional<Vehicle> vehicleOpt = vehicleService.findById(vehicleId);

        if (userOpt.isEmpty() || vehicleOpt.isEmpty()) {
            response.put("status", "error");
            response.put("message", "User or vehicle not found");
            return ResponseEntity.badRequest().body(response);
        }

        boolean isFavorite = favoriteService.toggleFavorite(userOpt.get(), vehicleOpt.get());
        response.put("status", "success");
        response.put("isFavorite", isFavorite);
        return ResponseEntity.ok(response);
    }

    @GetMapping("/vehicles/{id}/favorite-status")
    public ResponseEntity<Map<String, Object>> getFavoriteStatus(
            @PathVariable("id") Long id,
            Authentication authentication) {

        Map<String, Object> response = new HashMap<>();

        if (authentication == null) {
            response.put("isFavorite", false);
            return ResponseEntity.ok(response);
        }

        Optional<User> userOpt = userService.findByEmail(authentication.getName());
        Optional<Vehicle> vehicleOpt = vehicleService.findById(id);

        if (userOpt.isPresent() && vehicleOpt.isPresent()) {
            response.put("isFavorite", favoriteService.isFavorite(userOpt.get(), vehicleOpt.get()));
        } else {
            response.put("isFavorite", false);
        }

        return ResponseEntity.ok(response);
    }
}
