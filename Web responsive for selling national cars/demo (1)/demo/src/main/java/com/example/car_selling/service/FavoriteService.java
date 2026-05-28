package com.example.car_selling.service;

import com.example.car_selling.model.Favorite;
import com.example.car_selling.model.User;
import com.example.car_selling.model.Vehicle;
import com.example.car_selling.repository.FavoriteRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class FavoriteService {

    private final FavoriteRepository favoriteRepository;

    public FavoriteService(FavoriteRepository favoriteRepository) {
        this.favoriteRepository = favoriteRepository;
    }

    public List<Vehicle> getUserFavorites(User user) {
        return favoriteRepository.findByUser(user).stream()
                .map(Favorite::getVehicle)
                .collect(Collectors.toList());
    }

    public boolean isFavorite(User user, Vehicle vehicle) {
        return favoriteRepository.existsByUserAndVehicle(user, vehicle);
    }

    @Transactional
    public boolean toggleFavorite(User user, Vehicle vehicle) {
        if (favoriteRepository.existsByUserAndVehicle(user, vehicle)) {
            favoriteRepository.deleteByUserAndVehicle(user, vehicle);
            return false; // Removed from favorites
        } else {
            favoriteRepository.save(new Favorite(user, vehicle));
            return true; // Added to favorites
        }
    }

    public long countUserFavorites(User user) {
        return favoriteRepository.countByUser(user);
    }
}
