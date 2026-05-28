package com.example.car_selling.controller;

import com.example.car_selling.model.User;
import com.example.car_selling.model.Vehicle;
import com.example.car_selling.service.FavoriteService;
import com.example.car_selling.service.UserService;
import com.example.car_selling.service.VehicleService;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@Controller
@RequestMapping("/favorites")
public class FavoriteController {

    private final FavoriteService favoriteService;
    private final UserService userService;
    private final VehicleService vehicleService;

    public FavoriteController(FavoriteService favoriteService, UserService userService, VehicleService vehicleService) {
        this.favoriteService = favoriteService;
        this.userService = userService;
        this.vehicleService = vehicleService;
    }

    @GetMapping
    public String favoritesPage(Authentication authentication, Model model) {
        User user = userService.findByEmail(authentication.getName())
                .orElseThrow(() -> new RuntimeException("User not found"));

        List<Vehicle> favorites = favoriteService.getUserFavorites(user);
        model.addAttribute("favorites", favorites);
        return "favorites";
    }

    @PostMapping("/toggle/{vehicleId}")
    @ResponseBody
    public String toggleFavorite(@PathVariable("vehicleId") Long vehicleId, Authentication authentication) {
        User user = userService.findByEmail(authentication.getName())
                .orElseThrow(() -> new RuntimeException("User not found"));

        Optional<Vehicle> vehicleOpt = vehicleService.findById(vehicleId);
        if (vehicleOpt.isEmpty()) {
            return "{\"status\":\"error\",\"message\":\"Vehicle not found\"}";
        }

        boolean isFavorite = favoriteService.toggleFavorite(user, vehicleOpt.get());
        return "{\"status\":\"success\",\"isFavorite\":" + isFavorite + "}";
    }
}
