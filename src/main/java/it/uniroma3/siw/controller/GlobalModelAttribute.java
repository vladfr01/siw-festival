package it.uniroma3.siw.controller;

import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ModelAttribute;
import java.security.Principal;

@ControllerAdvice
public class GlobalModelAttribute {

    // il nome di chi ha fatto login (o null, se nessuno)
    @ModelAttribute("currentUser")
    public String currentUser(Principal principal) {
        return principal != null ? principal.getName() : null;
    }

    // true se chi guarda è un amministratore
    @ModelAttribute("isAdmin")
    public boolean isAdmin(Authentication authentication) {
        return authentication != null
                && authentication.getAuthorities().stream()
                .anyMatch(a -> a.getAuthority().equals("ROLE_ADMIN"));
    }

}
