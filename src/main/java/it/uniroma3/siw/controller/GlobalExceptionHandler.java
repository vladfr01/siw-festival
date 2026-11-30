package it.uniroma3.siw.controller;

import org.springframework.http.HttpStatus;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.method.annotation.MethodArgumentTypeMismatchException;
import java.util.NoSuchElementException;


//il responsabile di sala -> quando un ordine va storto accompagna il cliente iun una pagina "gentile"

@ControllerAdvice
public class GlobalExceptionHandler {

    // indirizzo con un id che non è un numero, es. /festivals/ciao
    @ExceptionHandler(MethodArgumentTypeMismatchException.class)
    @ResponseStatus(HttpStatus.NOT_FOUND)
    public String wrongAddress(Model model) {
        model.addAttribute("message", "La pagina che cerchi non esiste.");
        return "problem"; // -> mostra in ritorno la pagina web dell'errore
    }

    // qualcosa cercato con orElseThrow() che non c'è, es. un film inesistente
    @ExceptionHandler(NoSuchElementException.class)
    @ResponseStatus(HttpStatus.NOT_FOUND)
    public String notFound(Model model) {
        model.addAttribute("message", "L'elemento che cerchi non esiste.");
        return "problem"; // -> mostra in ritorno la pagina web dell'errore
    }

}
