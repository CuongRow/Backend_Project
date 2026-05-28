package com.example.car_selling.service;

import com.example.car_selling.dto.InquiryDto;
import com.example.car_selling.model.Inquiry;
import com.example.car_selling.model.User;
import com.example.car_selling.model.Vehicle;
import com.example.car_selling.model.enums.InquiryStatus;
import com.example.car_selling.repository.InquiryRepository;
import com.example.car_selling.repository.VehicleRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
public class InquiryService {

    private final InquiryRepository inquiryRepository;
    private final VehicleRepository vehicleRepository;

    public InquiryService(InquiryRepository inquiryRepository, VehicleRepository vehicleRepository) {
        this.inquiryRepository = inquiryRepository;
        this.vehicleRepository = vehicleRepository;
    }

    @Transactional
    public Inquiry createInquiry(InquiryDto dto, User user) {
        Inquiry inquiry = new Inquiry();
        inquiry.setName(dto.getName());
        inquiry.setEmail(dto.getEmail());
        inquiry.setPhone(dto.getPhone());
        inquiry.setMessage(dto.getMessage());
        inquiry.setUser(user);
        inquiry.setStatus(InquiryStatus.PENDING);

        if (dto.getVehicleId() != null) {
            Optional<Vehicle> vehicle = vehicleRepository.findById(dto.getVehicleId());
            vehicle.ifPresent(inquiry::setVehicle);
        }

        return inquiryRepository.save(inquiry);
    }

    public List<Inquiry> findAll() {
        return inquiryRepository.findAllByOrderByCreatedAtDesc();
    }

    public List<Inquiry> findByUser(User user) {
        return inquiryRepository.findByUser(user);
    }

    public Optional<Inquiry> findById(Long id) {
        return inquiryRepository.findById(id);
    }

    @Transactional
    public Inquiry updateStatus(Long id, InquiryStatus status) {
        Inquiry inquiry = inquiryRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Inquiry not found"));
        inquiry.setStatus(status);
        return inquiryRepository.save(inquiry);
    }

    public long count() {
        return inquiryRepository.count();
    }

    public long countPending() {
        return inquiryRepository.countByStatus(InquiryStatus.PENDING);
    }
}
