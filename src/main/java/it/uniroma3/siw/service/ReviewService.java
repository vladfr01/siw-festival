package it.uniroma3.siw.service;

import it.uniroma3.siw.model.Review;
import it.uniroma3.siw.model.User;
import it.uniroma3.siw.repository.ReviewRepository;
import it.uniroma3.siw.repository.UserRepository;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class ReviewService {

    private final ReviewRepository reviewRepository;
    private final UserRepository userRepository;

    public ReviewService(ReviewRepository reviewRepository, UserRepository userRepository) {
        this.reviewRepository = reviewRepository;
        this.userRepository = userRepository;
    }

    // dà la recensione SOLO al suo autore (per mostrare il modulo di modifica)
    @Transactional(readOnly = true)
    public Review findForEdit(Long reviewId, String username) {
        Review review = reviewRepository.findById(reviewId).orElseThrow();
        checkAuthor(review, username);
        return review;
    }

    @Transactional
    public Review update(Long reviewId, Integer rating, String text, String username) {
        Review review = reviewRepository.findById(reviewId).orElseThrow();
        checkAuthor(review, username);
        review.setRating(rating);
        review.setText(text);
        return reviewRepository.save(review);
    }

    // REGOLA: solo l'autore può modificare la propria recensione
    private void checkAuthor(Review review, String username) {
        User current = userRepository.findByUsername(username).orElseThrow();
        if (!current.equals(review.getAuthor())) {
            throw new AccessDeniedException("Solo l'autore può modificare questa recensione");
        }
    }
}