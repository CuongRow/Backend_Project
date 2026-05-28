package com.example.car_selling.repository;

import com.example.car_selling.model.Inquiry;
import com.example.car_selling.model.User;
import com.example.car_selling.model.enums.InquiryStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface InquiryRepository extends JpaRepository<Inquiry, Long> {
    List<Inquiry> findByUser(User user);
    List<Inquiry> findByStatus(InquiryStatus status);
    List<Inquiry> findAllByOrderByCreatedAtDesc();
    long countByStatus(InquiryStatus status);
}
