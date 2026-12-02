package it.uniroma3.siw.repository;

import it.uniroma3.siw.model.Review;
import org.springframework.data.jpa.repository.JpaRepository;

// MAGAZZINIERE delle recensioni
public interface ReviewRepository extends JpaRepository<Review, Long> {
}
