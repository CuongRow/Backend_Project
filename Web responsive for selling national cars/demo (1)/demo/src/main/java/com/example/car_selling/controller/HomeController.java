package com.example.car_selling.controller;

import com.example.car_selling.model.Vehicle;
import com.example.car_selling.service.VehicleService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import java.util.List;

@Controller
public class HomeController {

    private final VehicleService vehicleService;

    public HomeController(VehicleService vehicleService) {
        this.vehicleService = vehicleService;
    }

    @GetMapping({"/", "/index"})
    public String home(Model model) {
        List<Vehicle> featuredVehicles = vehicleService.findLatest(8);
        List<String> brands = vehicleService.findAllBrands();
        long totalVehicles = vehicleService.countAvailable();

        model.addAttribute("featuredVehicles", featuredVehicles);
        model.addAttribute("brands", brands);
        model.addAttribute("totalVehicles", totalVehicles);
        return "index";
    }
}
