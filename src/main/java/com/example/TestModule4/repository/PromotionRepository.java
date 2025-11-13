package com.example.TestModule4.repository;

import com.example.TestModule4.model.Promotion;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;

@Repository
public interface PromotionRepository extends JpaRepository<Promotion, Long> {

    List<Promotion> findByDiscountAmount(Double discountAmount);

    List<Promotion> findByStartDate(LocalDate startDate);

    List<Promotion> findByEndDate(LocalDate endDate);

    @Query("SELECT p FROM Promotion p WHERE " +
            "(:discountAmount IS NULL OR p.discountAmount = :discountAmount) AND " +
            "(:startDate IS NULL OR p.startDate = :startDate) AND " +
            "(:endDate IS NULL OR p.endDate = :endDate)")
    List<Promotion> searchPromotions(@Param("discountAmount") Double discountAmount,
                                     @Param("startDate") LocalDate startDate,
                                     @Param("endDate") LocalDate endDate);
}