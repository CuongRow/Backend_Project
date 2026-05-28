package com.example.car_selling.controller;

import com.example.car_selling.model.Inquiry;
import com.example.car_selling.model.User;
import com.example.car_selling.model.Vehicle;
import com.example.car_selling.model.enums.*;
import com.example.car_selling.service.InquiryService;
import com.example.car_selling.service.UserService;
import com.example.car_selling.service.VehicleService;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.List;
import java.util.Optional;

@Controller
@RequestMapping("/admin")
public class AdminController {

    private final VehicleService vehicleService;
    private final UserService userService;
    private final InquiryService inquiryService;

    public AdminController(VehicleService vehicleService, UserService userService, InquiryService inquiryService) {
        this.vehicleService = vehicleService;
        this.userService = userService;
        this.inquiryService = inquiryService;
    }

    @GetMapping
    public String dashboard(Model model) {
        model.addAttribute("totalVehicles", vehicleService.count());
        model.addAttribute("availableVehicles", vehicleService.countAvailable());
        model.addAttribute("totalUsers", userService.count());
        model.addAttribute("totalInquiries", inquiryService.count());
        model.addAttribute("pendingInquiries", inquiryService.countPending());
        model.addAttribute("recentInquiries", inquiryService.findAll().stream().limit(5).toList());
        return "admin/dashboard";
    }

    // Vehicle Management
    @GetMapping("/vehicles")
    public String vehicleList(Model model) {
        model.addAttribute("vehicles", vehicleService.findAll());
        return "admin/vehicles";
    }

    @GetMapping("/vehicles/new")
    public String newVehicleForm(Model model) {
        model.addAttribute("vehicle", new Vehicle());
        model.addAttribute("fuelTypes", FuelType.values());
        model.addAttribute("transmissions", Transmission.values());
        model.addAttribute("bodyTypes", BodyType.values());
        model.addAttribute("isNew", true);
        return "admin/vehicle-form";
    }

    @GetMapping("/vehicles/edit/{id}")
    public String editVehicleForm(@PathVariable("id") Long id, Model model) {
        Optional<Vehicle> vehicle = vehicleService.findById(id);
        if (vehicle.isEmpty()) {
            return "redirect:/admin/vehicles";
        }
        model.addAttribute("vehicle", vehicle.get());
        model.addAttribute("fuelTypes", FuelType.values());
        model.addAttribute("transmissions", Transmission.values());
        model.addAttribute("bodyTypes", BodyType.values());
        model.addAttribute("isNew", false);
        return "admin/vehicle-form";
    }

    @PostMapping("/vehicles/save")
    public String saveVehicle(@Valid @ModelAttribute Vehicle vehicle,
                              BindingResult result,
                              RedirectAttributes redirectAttributes,
                              Model model) {
        if (result.hasErrors()) {
            model.addAttribute("fuelTypes", FuelType.values());
            model.addAttribute("transmissions", Transmission.values());
            model.addAttribute("bodyTypes", BodyType.values());
            model.addAttribute("isNew", vehicle.getId() == null);
            return "admin/vehicle-form";
        }

        vehicleService.save(vehicle);
        redirectAttributes.addFlashAttribute("successMessage", "Vehicle saved successfully!");
        return "redirect:/admin/vehicles";
    }

    @PostMapping("/vehicles/delete/{id}")
    public String deleteVehicle(@PathVariable("id") Long id, RedirectAttributes redirectAttributes) {
        vehicleService.delete(id);
        redirectAttributes.addFlashAttribute("successMessage", "Vehicle deleted successfully!");
        return "redirect:/admin/vehicles";
    }

    // User Management
    @GetMapping("/users")
    public String userList(Model model) {
        model.addAttribute("users", userService.findAll());
        return "admin/users";
    }

    @PostMapping("/users/delete/{id}")
    public String deleteUser(@PathVariable("id") Long id, RedirectAttributes redirectAttributes) {
        userService.deleteUser(id);
        redirectAttributes.addFlashAttribute("successMessage", "User deleted successfully!");
        return "redirect:/admin/users";
    }

    // Inquiry Management
    @GetMapping("/inquiries")
    public String inquiryList(Model model) {
        model.addAttribute("inquiries", inquiryService.findAll());
        model.addAttribute("statuses", InquiryStatus.values());
        return "admin/inquiries";
    }

    @PostMapping("/inquiries/{id}/status")
    public String updateInquiryStatus(@PathVariable("id") Long id,
                                       @RequestParam InquiryStatus status,
                                       RedirectAttributes redirectAttributes) {
        inquiryService.updateStatus(id, status);
        redirectAttributes.addFlashAttribute("successMessage", "Inquiry status updated!");
        return "redirect:/admin/inquiries";
    }
}
