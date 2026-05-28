package com.example.car_selling.controller;

import com.example.car_selling.dto.InquiryDto;
import com.example.car_selling.model.User;
import com.example.car_selling.model.Vehicle;
import com.example.car_selling.service.InquiryService;
import com.example.car_selling.service.UserService;
import com.example.car_selling.service.VehicleService;
import jakarta.validation.Valid;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.Optional;

@Controller
@RequestMapping("/inquiry")
public class InquiryController {

    private final InquiryService inquiryService;
    private final UserService userService;
    private final VehicleService vehicleService;

    public InquiryController(InquiryService inquiryService, UserService userService, VehicleService vehicleService) {
        this.inquiryService = inquiryService;
        this.userService = userService;
        this.vehicleService = vehicleService;
    }

    @GetMapping
    public String inquiryPage(@RequestParam(required = false) Long vehicleId, Model model, Authentication authentication) {
        InquiryDto dto = new InquiryDto();

        if (authentication != null) {
            User user = userService.findByEmail(authentication.getName()).orElse(null);
            if (user != null) {
                dto.setName(user.getFullName());
                dto.setEmail(user.getEmail());
                dto.setPhone(user.getPhone());
            }
        }

        if (vehicleId != null) {
            dto.setVehicleId(vehicleId);
            Optional<Vehicle> vehicle = vehicleService.findById(vehicleId);
            vehicle.ifPresent(v -> model.addAttribute("vehicle", v));
        }

        model.addAttribute("inquiry", dto);
        return "inquiry";
    }

    @PostMapping
    public String submitInquiry(@Valid @ModelAttribute("inquiry") InquiryDto dto,
                                BindingResult result,
                                Authentication authentication,
                                RedirectAttributes redirectAttributes,
                                Model model) {
        if (result.hasErrors()) {
            if (dto.getVehicleId() != null) {
                vehicleService.findById(dto.getVehicleId())
                        .ifPresent(v -> model.addAttribute("vehicle", v));
            }
            return "inquiry";
        }

        User user = null;
        if (authentication != null) {
            user = userService.findByEmail(authentication.getName()).orElse(null);
        }

        inquiryService.createInquiry(dto, user);
        redirectAttributes.addFlashAttribute("successMessage", "Your inquiry has been submitted successfully! We will contact you soon.");
        return "redirect:/inquiry?success";
    }
}
