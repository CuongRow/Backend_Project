package com.example.car_selling.controller;

import com.example.car_selling.model.Vehicle;
import com.example.car_selling.service.VehicleService;
import jakarta.servlet.http.HttpSession;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Controller
@RequestMapping("/compare")
public class CompareController {

    private final VehicleService vehicleService;

    public CompareController(VehicleService vehicleService) {
        this.vehicleService = vehicleService;
    }

    @GetMapping
    public String comparePage(HttpSession session, Model model) {
        @SuppressWarnings("unchecked")
        List<Long> compareIds = (List<Long>) session.getAttribute("compareIds");
        if (compareIds == null) {
            compareIds = new ArrayList<>();
        }

        List<Vehicle> vehicles = compareIds.stream()
                .map(vehicleService::findById)
                .filter(Optional::isPresent)
                .map(Optional::get)
                .collect(Collectors.toList());

        model.addAttribute("vehicles", vehicles);
        model.addAttribute("compareCount", vehicles.size());
        return "vehicles/compare";
    }

    @PostMapping("/add/{id}")
    @ResponseBody
    public String addToCompare(@PathVariable("id") Long id, HttpSession session) {
        @SuppressWarnings("unchecked")
        List<Long> compareIds = (List<Long>) session.getAttribute("compareIds");
        if (compareIds == null) {
            compareIds = new ArrayList<>();
        }

        if (compareIds.size() >= 4) {
            return "{\"status\":\"error\",\"message\":\"Maximum 4 vehicles can be compared\"}";
        }

        if (!compareIds.contains(id)) {
            compareIds.add(id);
            session.setAttribute("compareIds", compareIds);
        }

        return "{\"status\":\"success\",\"count\":" + compareIds.size() + "}";
    }

    @PostMapping("/remove/{id}")
    @ResponseBody
    public String removeFromCompare(@PathVariable("id") Long id, HttpSession session) {
        @SuppressWarnings("unchecked")
        List<Long> compareIds = (List<Long>) session.getAttribute("compareIds");
        if (compareIds != null) {
            compareIds.remove(id);
            session.setAttribute("compareIds", compareIds);
        }

        int count = compareIds != null ? compareIds.size() : 0;
        return "{\"status\":\"success\",\"count\":" + count + "}";
    }

    @PostMapping("/clear")
    @ResponseBody
    public String clearCompare(HttpSession session) {
        session.removeAttribute("compareIds");
        return "{\"status\":\"success\",\"count\":0}";
    }
}
