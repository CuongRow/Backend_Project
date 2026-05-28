package com.example.car_selling.controller;

import com.example.car_selling.dto.VehicleSearchDto;
import com.example.car_selling.model.User;
import com.example.car_selling.model.Vehicle;
import com.example.car_selling.model.enums.BodyType;
import com.example.car_selling.model.enums.FuelType;
import com.example.car_selling.service.FavoriteService;
import com.example.car_selling.service.UserService;
import com.example.car_selling.service.VehicleService;
import org.springframework.data.domain.Page;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.HashSet;
import java.util.List;
import java.util.Optional;
import java.util.Set;

@Controller
@RequestMapping("/vehicles")
public class VehicleController {

    private final VehicleService vehicleService;
    private final FavoriteService favoriteService;
    private final UserService userService;

    public VehicleController(VehicleService vehicleService, FavoriteService favoriteService, UserService userService) {
        this.vehicleService = vehicleService;
        this.favoriteService = favoriteService;
        this.userService = userService;
    }

    @GetMapping
    public String listVehicles(@ModelAttribute VehicleSearchDto searchDto, Model model, Authentication authentication) {
        Page<Vehicle> vehiclePage = vehicleService.search(searchDto);
        List<String> brands = vehicleService.findAllBrands();

        // Get user's favorite vehicle IDs
        Set<Long> favoriteIds = new HashSet<>();
        if (authentication != null) {
            Optional<User> user = userService.findByEmail(authentication.getName());
            if (user.isPresent()) {
                favoriteService.getUserFavorites(user.get())
                        .forEach(v -> favoriteIds.add(v.getId()));
            }
        }

        model.addAttribute("vehicles", vehiclePage.getContent());
        model.addAttribute("page", vehiclePage);
        model.addAttribute("searchDto", searchDto);
        model.addAttribute("brands", brands);
        model.addAttribute("fuelTypes", FuelType.values());
        model.addAttribute("bodyTypes", BodyType.values());
        model.addAttribute("favoriteIds", favoriteIds);
        return "vehicles/list";
    }

    @GetMapping("/{id}")
    public String vehicleDetail(@PathVariable("id") Long id, Model model, Authentication authentication) {
        Optional<Vehicle> vehicleOpt = vehicleService.findById(id);
        if (vehicleOpt.isEmpty()) {
            return "error/404";
        }

        Vehicle vehicle = vehicleOpt.get();
        List<Vehicle> similarVehicles = vehicleService.findSimilar(vehicle, 4);

        boolean isFavorite = false;
        if (authentication != null) {
            Optional<User> user = userService.findByEmail(authentication.getName());
            if (user.isPresent()) {
                isFavorite = favoriteService.isFavorite(user.get(), vehicle);
            }
        }

        model.addAttribute("vehicle", vehicle);
        model.addAttribute("similarVehicles", similarVehicles);
        model.addAttribute("isFavorite", isFavorite);
        return "vehicles/detail";
    }
}
