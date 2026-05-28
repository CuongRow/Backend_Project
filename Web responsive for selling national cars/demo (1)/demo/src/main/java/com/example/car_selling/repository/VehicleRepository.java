package com.example.car_selling.repository;

import com.example.car_selling.model.Vehicle;
import com.example.car_selling.model.enums.BodyType;
import com.example.car_selling.model.enums.FuelType;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import java.math.BigDecimal;
import java.util.List;

@Repository
public interface VehicleRepository extends JpaRepository<Vehicle, Long> {

    List<Vehicle> findByBrand(String brand);

    List<Vehicle> findByIsAvailableTrue();

    @Query("SELECT v FROM Vehicle v WHERE v.isAvailable = true ORDER BY v.createdAt DESC")
    List<Vehicle> findLatestVehicles(Pageable pageable);

    @Query("SELECT DISTINCT v.brand FROM Vehicle v ORDER BY v.brand")
    List<String> findAllBrands();

    @Query("SELECT v FROM Vehicle v WHERE v.isAvailable = true " +
           "AND (:brand IS NULL OR v.brand = :brand) " +
           "AND (:fuelType IS NULL OR v.fuelType = :fuelType) " +
           "AND (:bodyType IS NULL OR v.bodyType = :bodyType) " +
           "AND (:minPrice IS NULL OR v.price >= :minPrice) " +
           "AND (:maxPrice IS NULL OR v.price <= :maxPrice) " +
           "AND (:minYear IS NULL OR v.year >= :minYear) " +
           "AND (:maxYear IS NULL OR v.year <= :maxYear) " +
           "AND (:keyword IS NULL OR LOWER(v.brand) LIKE LOWER(CONCAT('%', :keyword, '%')) " +
           "     OR LOWER(v.model) LIKE LOWER(CONCAT('%', :keyword, '%')) " +
           "     OR LOWER(v.description) LIKE LOWER(CONCAT('%', :keyword, '%')))")
    Page<Vehicle> searchVehicles(
            @Param("brand") String brand,
            @Param("fuelType") FuelType fuelType,
            @Param("bodyType") BodyType bodyType,
            @Param("minPrice") BigDecimal minPrice,
            @Param("maxPrice") BigDecimal maxPrice,
            @Param("minYear") Integer minYear,
            @Param("maxYear") Integer maxYear,
            @Param("keyword") String keyword,
            Pageable pageable);

    @Query("SELECT v FROM Vehicle v WHERE v.isAvailable = true " +
           "AND v.id <> :vehicleId " +
           "AND (v.brand = :brand OR v.bodyType = :bodyType) " +
           "ORDER BY CASE WHEN v.brand = :brand THEN 0 ELSE 1 END")
    List<Vehicle> findSimilarVehicles(
            @Param("vehicleId") Long vehicleId,
            @Param("brand") String brand,
            @Param("bodyType") BodyType bodyType,
            Pageable pageable);

    long countByIsAvailableTrue();

    @Query("SELECT v FROM Vehicle v WHERE v.isAvailable = true " +
           "AND v.price BETWEEN :minBudget AND :maxBudget " +
           "AND (:bodyType IS NULL OR v.bodyType = :bodyType) " +
           "AND (:brand IS NULL OR v.brand = :brand) " +
           "AND (:fuelType IS NULL OR v.fuelType = :fuelType)")
    List<Vehicle> findRecommendations(
            @Param("minBudget") BigDecimal minBudget,
            @Param("maxBudget") BigDecimal maxBudget,
            @Param("bodyType") BodyType bodyType,
            @Param("brand") String brand,
            @Param("fuelType") FuelType fuelType,
            Pageable pageable);
}
