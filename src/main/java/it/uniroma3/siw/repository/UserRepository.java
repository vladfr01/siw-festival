package it.uniroma3.siw.repository;

import it.uniroma3.siw.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

public interface UserRepository extends JpaRepository<User, Long> {
    Optional<User> findByUsername(String username);    // per il LOGIN: "portami l'utente"
    boolean existsByUsername(String username);         // per la REGISTRAZIONE: "esiste già?"
}
