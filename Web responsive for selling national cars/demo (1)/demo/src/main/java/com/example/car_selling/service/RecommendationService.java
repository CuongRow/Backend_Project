package com.example.car_selling.service;

import com.example.car_selling.model.Vehicle;
import com.example.car_selling.model.enums.BodyType;
import com.example.car_selling.model.enums.FuelType;
import com.example.car_selling.repository.VehicleRepository;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.*;
import java.util.stream.Collectors;

@Service
public class RecommendationService {

    private final VehicleRepository vehicleRepository;

    public RecommendationService(VehicleRepository vehicleRepository) {
        this.vehicleRepository = vehicleRepository;
    }

    /**
     * Smart rule-based recommendation engine.
     * Analyzes user preferences and returns scored vehicle recommendations.
     */
    public List<Vehicle> getRecommendations(
            BigDecimal budget,
            String preferredBodyType,
            String preferredBrand,
            String preferredFuelType,
            String usage) {

        // Calculate budget range (±20%)
        BigDecimal minBudget = budget.multiply(BigDecimal.valueOf(0.7));
        BigDecimal maxBudget = budget.multiply(BigDecimal.valueOf(1.3));

        BodyType bodyType = null;
        FuelType fuelType = null;

        // Map usage to body type if no explicit preference
        if (preferredBodyType != null && !preferredBodyType.isEmpty()) {
            try {
                bodyType = BodyType.valueOf(preferredBodyType);
            } catch (IllegalArgumentException ignored) {}
        } else if (usage != null) {
            bodyType = mapUsageToBodyType(usage);
        }

        if (preferredFuelType != null && !preferredFuelType.isEmpty()) {
            try {
                fuelType = FuelType.valueOf(preferredFuelType);
            } catch (IllegalArgumentException ignored) {}
        }

        String brand = (preferredBrand != null && !preferredBrand.isEmpty()) ? preferredBrand : null;

        // Get base recommendations from repository
        List<Vehicle> candidates = vehicleRepository.findRecommendations(
                minBudget, maxBudget, bodyType, brand, fuelType,
                PageRequest.of(0, 50)
        );

        // Score and sort
        final BodyType finalBodyType = bodyType;
        final FuelType finalFuelType = fuelType;

        return candidates.stream()
                .sorted((a, b) -> {
                    int scoreA = calculateScore(a, budget, finalBodyType, brand, finalFuelType, usage);
                    int scoreB = calculateScore(b, budget, finalBodyType, brand, finalFuelType, usage);
                    return Integer.compare(scoreB, scoreA); // Descending
                })
                .limit(8)
                .collect(Collectors.toList());
    }

    private int calculateScore(Vehicle vehicle, BigDecimal budget, BodyType bodyType,
                                String brand, FuelType fuelType, String usage) {
        int score = 50; // Base score

        // Price proximity to budget (closer = better)
        double priceDiff = Math.abs(vehicle.getPrice().subtract(budget).doubleValue());
        double budgetVal = budget.doubleValue();
        if (priceDiff < budgetVal * 0.1) score += 30;
        else if (priceDiff < budgetVal * 0.2) score += 20;
        else if (priceDiff < budgetVal * 0.3) score += 10;

        // Brand match
        if (brand != null && vehicle.getBrand().equalsIgnoreCase(brand)) score += 20;

        // Body type match
        if (bodyType != null && vehicle.getBodyType() == bodyType) score += 15;

        // Fuel type match
        if (fuelType != null && vehicle.getFuelType() == fuelType) score += 15;

        // Usage-based scoring
        if (usage != null) {
            switch (usage.toLowerCase()) {
                case "family":
                    if (vehicle.getSeats() >= 5) score += 10;
                    if (vehicle.getBodyType() == BodyType.SUV || vehicle.getBodyType() == BodyType.VAN) score += 10;
                    break;
                case "city":
                    if (vehicle.getBodyType() == BodyType.HATCHBACK || vehicle.getBodyType() == BodyType.SEDAN) score += 10;
                    if (vehicle.getFuelType() == FuelType.ELECTRIC || vehicle.getFuelType() == FuelType.HYBRID) score += 10;
                    break;
                case "luxury":
                    if (vehicle.getPrice().compareTo(BigDecimal.valueOf(50000)) > 0) score += 10;
                    if (Arrays.asList("BMW", "Mercedes-Benz", "Audi", "Lexus", "Porsche").contains(vehicle.getBrand())) score += 15;
                    break;
                case "sport":
                    if (vehicle.getHorsepower() > 250) score += 15;
                    if (vehicle.getBodyType() == BodyType.SPORTS || vehicle.getBodyType() == BodyType.COUPE) score += 10;
                    break;
                case "eco":
                    if (vehicle.getFuelType() == FuelType.ELECTRIC) score += 20;
                    if (vehicle.getFuelType() == FuelType.HYBRID || vehicle.getFuelType() == FuelType.PLUGIN_HYBRID) score += 15;
                    break;
            }
        }

        // Newer cars get a small bonus
        if (vehicle.getYear() >= 2024) score += 5;

        return score;
    }

    private BodyType mapUsageToBodyType(String usage) {
        return switch (usage.toLowerCase()) {
            case "family" -> BodyType.SUV;
            case "city" -> BodyType.HATCHBACK;
            case "luxury" -> BodyType.SEDAN;
            case "sport" -> BodyType.SPORTS;
            case "adventure" -> BodyType.SUV;
            default -> null;
        };
    }
}
