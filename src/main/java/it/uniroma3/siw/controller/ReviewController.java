package it.uniroma3.siw.controller;

import it.uniroma3.siw.model.Review;
import it.uniroma3.siw.service.ReviewService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.security.Principal;

@Controller
public class ReviewController {

    private final ReviewService reviewService;

    public ReviewController(ReviewService reviewService) {
        this.reviewService = reviewService;
    }

    @GetMapping("/reviews/{id}/edit")
    public String editForm(@PathVariable Long id, Principal principal, Model model) {
        model.addAttribute("review", reviewService.findForEdit(id, principal.getName()));
        return "reviews/edit";
    }

    @PostMapping("/reviews/{id}/edit")
    public String update(@PathVariable Long id, @RequestParam Integer rating,
                         @RequestParam String text, Principal principal) {
        Review review = reviewService.update(id, rating, text, principal.getName());
        return "redirect:/movies/" + review.getMovie().getId();
    }
}
