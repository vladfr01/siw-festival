package it.uniroma3.siw.service;

import it.uniroma3.siw.model.User;
import it.uniroma3.siw.repository.UserRepository;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class UserService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    public UserService(UserRepository userRepository, PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @Transactional
    public User register(User user) {
        // REGOLA: lo username deve essere libero
        if (userRepository.existsByUsername(user.getUsername())) {
            throw new IllegalArgumentException("Questo username è già in uso");
        }
        // la password si salva SOLO cifrata
        user.setPassword(passwordEncoder.encode(user.getPassword()));
        // il ruolo lo decide il server, mai il modulo
        user.setRole("USER");
        return userRepository.save(user);
    }

}
