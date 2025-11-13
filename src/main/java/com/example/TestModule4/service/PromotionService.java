package com.example.TestModule4.service;

import com.example.TestModule4.model.Promotion;
import com.example.TestModule4.repository.PromotionRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Service
public class PromotionService {

    @Autowired
    private PromotionRepository promotionRepository;

    public List<Promotion> findAll() {
        return promotionRepository.findAll();
    }

    public Optional<Promotion> findById(Long id) {
        return promotionRepository.findById(id);
    }

    public Promotion save(Promotion promotion) {
        return promotionRepository.save(promotion);
    }

    public void deleteById(Long id) {
        promotionRepository.deleteById(id);
    }

    public List<Promotion> searchByDiscountAmount(Double discountAmount) {
        return promotionRepository.findByDiscountAmount(discountAmount);
    }

    public List<Promotion> searchByStartDate(LocalDate startDate) {
        return promotionRepository.findByStartDate(startDate);
    }

    public List<Promotion> searchByEndDate(LocalDate endDate) {
        return promotionRepository.findByEndDate(endDate);
    }

    public List<Promotion> searchPromotions(Double discountAmount,
                                            LocalDate startDate,
                                            LocalDate endDate) {
        return promotionRepository.searchPromotions(discountAmount, startDate, endDate);
    }

    public boolean validatePromotion(Promotion promotion) {
        if (promotion.getStartDate().isBefore(LocalDate.now())) {
            return false;
        }

        if (!promotion.getEndDate().isAfter(promotion.getStartDate())) {
            return false;
        }

        return true;
    }
}