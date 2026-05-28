package com.example.car_selling.service;

import com.example.car_selling.dto.VehicleSearchDto;
import com.example.car_selling.model.Vehicle;
import com.example.car_selling.model.enums.BodyType;
import com.example.car_selling.repository.VehicleRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
public class VehicleService {

    private final VehicleRepository vehicleRepository;

    public VehicleService(VehicleRepository vehicleRepository) {
        this.vehicleRepository = vehicleRepository;
    }

    public List<Vehicle> findAll() {
        return vehicleRepository.findAll();
    }

    public Optional<Vehicle> findById(Long id) {
        return vehicleRepository.findById(id);
    }

    public List<Vehicle> findLatest(int count) {
        return vehicleRepository.findLatestVehicles(PageRequest.of(0, count));
    }

    public List<String> findAllBrands() {
        return vehicleRepository.findAllBrands();
    }

    public Page<Vehicle> search(VehicleSearchDto searchDto) {
        Sort sort = Sort.by(
                searchDto.getSortDir().equalsIgnoreCase("asc") ? Sort.Direction.ASC : Sort.Direction.DESC,
                searchDto.getSortBy()
        );
        Pageable pageable = PageRequest.of(searchDto.getPage(), searchDto.getSize(), sort);

        String brand = (searchDto.getBrand() != null && !searchDto.getBrand().isEmpty()) ? searchDto.getBrand() : null;
        String keyword = (searchDto.getKeyword() != null && !searchDto.getKeyword().isEmpty()) ? searchDto.getKeyword() : null;

        return vehicleRepository.searchVehicles(
                brand,
                searchDto.getFuelType(),
                searchDto.getBodyType(),
                searchDto.getMinPrice(),
                searchDto.getMaxPrice(),
                searchDto.getMinYear(),
                searchDto.getMaxYear(),
                keyword,
                pageable
        );
    }

    public List<Vehicle> findSimilar(Vehicle vehicle, int count) {
        return vehicleRepository.findSimilarVehicles(
                vehicle.getId(),
                vehicle.getBrand(),
                vehicle.getBodyType(),
                PageRequest.of(0, count)
        );
    }

    @Transactional
    public Vehicle save(Vehicle vehicle) {
        return vehicleRepository.save(vehicle);
    }

    @Transactional
    public void delete(Long id) {
        vehicleRepository.deleteById(id);
    }

    public long count() {
        return vehicleRepository.count();
    }

    public long countAvailable() {
        return vehicleRepository.countByIsAvailableTrue();
    }
}
