package com.example.car_selling.repository;

import com.example.car_selling.model.Favorite;
import com.example.car_selling.model.User;
import com.example.car_selling.model.Vehicle;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;
import java.util.Optional;

@Repository
public interface FavoriteRepository extends JpaRepository<Favorite, Long> {
    List<Favorite> findByUser(User user);
    Optional<Favorite> findByUserAndVehicle(User user, Vehicle vehicle);
    boolean existsByUserAndVehicle(User user, Vehicle vehicle);
    void deleteByUserAndVehicle(User user, Vehicle vehicle);
    long countByUser(User user);
}
