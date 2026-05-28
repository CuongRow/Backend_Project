package com.example.car_selling.controller;

import com.example.car_selling.model.Vehicle;
import com.example.car_selling.model.enums.BodyType;
import com.example.car_selling.model.enums.FuelType;
import com.example.car_selling.service.RecommendationService;
import com.example.car_selling.service.VehicleService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.math.BigDecimal;
import java.util.List;

@Controller
@RequestMapping("/recommendations")
public class RecommendationController {

    private final RecommendationService recommendationService;
    private final VehicleService vehicleService;

    public RecommendationController(RecommendationService recommendationService, VehicleService vehicleService) {
        this.recommendationService = recommendationService;
        this.vehicleService = vehicleService;
    }

    @GetMapping
    public String recommendationPage(Model model) {
        model.addAttribute("brands", vehicleService.findAllBrands());
        model.addAttribute("bodyTypes", BodyType.values());
        model.addAttribute("fuelTypes", FuelType.values());
        return "recommendations";
    }

    @PostMapping
    public String getRecommendations(
            @RequestParam BigDecimal budget,
            @RequestParam(required = false) String bodyType,
            @RequestParam(required = false) String brand,
            @RequestParam(required = false) String fuelType,
            @RequestParam(required = false) String usage,
            Model model) {

        List<Vehicle> recommendations = recommendationService.getRecommendations(
                budget, bodyType, brand, fuelType, usage);

        model.addAttribute("recommendations", recommendations);
        model.addAttribute("budget", budget);
        model.addAttribute("brands", vehicleService.findAllBrands());
        model.addAttribute("bodyTypes", BodyType.values());
        model.addAttribute("fuelTypes", FuelType.values());
        model.addAttribute("selectedUsage", usage);
        model.addAttribute("hasResults", true);
        return "recommendations";
    }
}
