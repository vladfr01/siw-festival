package it.uniroma3.siw.controller.validator;

import it.uniroma3.siw.model.Festival;
import org.springframework.stereotype.Component;
import org.springframework.validation.Errors;
import org.springframework.validation.Validator;
import java.time.LocalDate;

@Component
public class FestivalValidator implements Validator {

    // "di quali oggetti ti occupi?" → dei Festival
    @Override
    public boolean supports(Class<?> clazz) {
        return Festival.class.equals(clazz);
    }

    // il controllo vero e proprio
    @Override
    public void validate(Object target, Errors errors) {
        Festival festival = (Festival) target;
        LocalDate start = festival.getStartDate();
        LocalDate end = festival.getEndDate();

        if (start != null && end != null && end.isBefore(start)) {
            errors.rejectValue("endDate", "festival.dates",
                    "La data di fine non può essere prima di quella di inizio");
        }
    }
}