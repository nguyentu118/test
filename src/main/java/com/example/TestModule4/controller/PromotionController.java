package com.example.TestModule4.controller;

import com.example.TestModule4.model.Promotion;
import com.example.TestModule4.service.PromotionService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.time.LocalDate;
import java.util.List;

@Controller
@RequestMapping("/promotions")
public class PromotionController {

    @Autowired
    private PromotionService promotionService;

    @GetMapping
    public String listPromotions(Model model) {
        List<Promotion> promotions = promotionService.findAll();
        model.addAttribute("promotions", promotions);
        return "promotion/list";
    }

    @GetMapping("/create")
    public String showCreateForm(Model model) {
        model.addAttribute("promotion", new Promotion());
        return "promotion/create";
    }

    @PostMapping("/create")
    public String createPromotion(@Valid @ModelAttribute("promotion") Promotion promotion,
                                  BindingResult bindingResult,
                                  RedirectAttributes redirectAttributes,
                                  Model model) {

        if (bindingResult.hasErrors()) {
            return "promotion/create";
        }

        if (promotion.getStartDate().isBefore(LocalDate.now())) {
            model.addAttribute("startDateError",
                    "Thời gian bắt đầu phải lớn hơn thời gian hiện tại");
            return "promotion/create";
        }

        if (!promotion.getEndDate().isAfter(promotion.getStartDate())) {
            model.addAttribute("endDateError",
                    "Thời gian kết thúc phải lớn hơn thời gian bắt đầu ít nhất 1 ngày");
            return "promotion/create";
        }

        promotionService.save(promotion);
        redirectAttributes.addFlashAttribute("message",
                "Thêm chương trình khuyến mãi thành công!");

        return "redirect:/promotions";
    }

    @GetMapping("/edit/{id}")
    public String showEditForm(@PathVariable Long id, Model model) {
        Promotion promotion = promotionService.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Invalid promotion Id:" + id));
        model.addAttribute("promotion", promotion);
        return "promotion/edit";
    }

    @PostMapping("/edit/{id}")
    public String updatePromotion(@PathVariable Long id,
                                  @Valid @ModelAttribute("promotion") Promotion promotion,
                                  BindingResult bindingResult,
                                  RedirectAttributes redirectAttributes,
                                  Model model) {

        if (bindingResult.hasErrors()) {
            promotion.setId(id);
            return "promotion/edit";
        }

        if (promotion.getStartDate().isBefore(LocalDate.now())) {
            model.addAttribute("startDateError",
                    "Thời gian bắt đầu phải lớn hơn thời gian hiện tại");
            promotion.setId(id);
            return "promotion/edit";
        }

        if (!promotion.getEndDate().isAfter(promotion.getStartDate())) {
            model.addAttribute("endDateError",
                    "Thời gian kết thúc phải lớn hơn thời gian bắt đầu ít nhất 1 ngày");
            promotion.setId(id);
            return "promotion/edit";
        }

        promotion.setId(id);
        promotionService.save(promotion);
        redirectAttributes.addFlashAttribute("message",
                "Cập nhật chương trình khuyến mãi thành công!");

        return "redirect:/promotions";
    }

    @GetMapping("/delete/{id}")
    public String deletePromotion(@PathVariable Long id,
                                  RedirectAttributes redirectAttributes) {
        promotionService.deleteById(id);
        redirectAttributes.addFlashAttribute("message",
                "Xóa chương trình khuyến mãi thành công!");
        return "redirect:/promotions";
    }

    @GetMapping("/search")
    public String searchPromotions(
            @RequestParam(required = false) Double discountAmount,
            @RequestParam(required = false) @DateTimeFormat(pattern = "yyyy-MM-dd") LocalDate startDate,
            @RequestParam(required = false) @DateTimeFormat(pattern = "yyyy-MM-dd") LocalDate endDate,
            Model model) {

        List<Promotion> promotions;

        if (discountAmount != null || startDate != null || endDate != null) {
            promotions = promotionService.searchPromotions(discountAmount, startDate, endDate);
        } else {
            promotions = promotionService.findAll();
        }

        model.addAttribute("promotions", promotions);
        model.addAttribute("discountAmount", discountAmount);
        model.addAttribute("startDate", startDate);
        model.addAttribute("endDate", endDate);

        return "promotion/list";
    }
}