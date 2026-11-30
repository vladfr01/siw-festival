//CAMERIERE
package it.uniroma3.siw.controller;

//tutti i diversi import

import it.uniroma3.siw.controller.validator.FestivalValidator;
import it.uniroma3.siw.model.Festival;
import it.uniroma3.siw.service.FestivalService;
import it.uniroma3.siw.service.ScreeningService;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import it.uniroma3.siw.controller.validator.FestivalValidator;

import java.time.LocalDateTime;
import java.util.Optional;


@Controller
public class FestivalController {

    //creo variabile cuoco dentro questa classe
    private final FestivalService festivalService;
    private final ScreeningService screeningService;
    private final FestivalValidator festivalValidator;

    public FestivalController(FestivalService festivalService, ScreeningService screeningService, FestivalValidator festivalValidator) {
        this.festivalService = festivalService;
        this.screeningService = screeningService;
        this.festivalValidator = festivalValidator;
    }

    //il cameriere porta al cliente il modulo vuoto per inserire il nuovo piatto dentro al menu
    @GetMapping("/festivals/new") //la voce del menu "voglio aggiungere un festival"
    public String newForm(Model model) {
        model.addAttribute("festival", new Festival());
        return "festivals/form";
    }

    //il cameriere riceve il modulo compilato
    @PostMapping("/festivals")
    public String save(@Valid @ModelAttribute("festival") Festival festival, BindingResult bindingResult){
        festivalValidator.validate(festival, bindingResult);
        if(bindingResult.hasErrors()){return "festivals/form";} //rimostra il modulo con gli errori
        Festival saved = festivalService.save(festival); // il salvataggio del cuoco (che poi farebbe il magazzino)
        return "redirect:/festivals/" + saved.getId();
    }

    @GetMapping("/festivals/{id}")
    public String show(@PathVariable Long id, Model model) {
        Optional<Festival> festival = festivalService.findById(id);
        if (festival.isEmpty()) {
            return "redirect:/festivals";
        }
        model.addAttribute("festival", festival.get());
        model.addAttribute("screenings", screeningService.findByFestival(id));
        return "festivals/show";
    }

    @GetMapping("/festivals")
    public String list(@RequestParam(required = false) String city, Model model){
        if (city == null || city.isBlank()) {
            model.addAttribute("festivals", festivalService.findAll());
        } else {
            model.addAttribute("festivals", festivalService.findByCity(city));
        }
        model.addAttribute("city", city);
        return "festivals/list";
    }

    @PostMapping("/festivals/{id}/delete")
    public String delete(@PathVariable Long id) {
        festivalService.deleteById(id);
        return "redirect:/festivals";
    }

    // porta il modulo per programmare una proiezione in questo festival
    @GetMapping("/festivals/{id}/screenings/new")
    public String newScreeningForm(@PathVariable Long id, Model model) {
        Optional<Festival> festival = festivalService.findById(id);
        if (festival.isEmpty()) {
            return "redirect:/festivals";
        }
        model.addAttribute("festival", festival.get());
        return "screenings/form";
    }

    // riceve il modulo compilato
    @PostMapping("/festivals/{id}/screenings")
    public String scheduleScreening(@PathVariable Long id, @RequestParam Long movieId, @RequestParam Long roomId, @RequestParam LocalDateTime startTime, Model model) {
        try {
            screeningService.schedule(movieId, roomId, startTime);
        } catch (IllegalArgumentException e) {
            model.addAttribute("festival", festivalService.findById(id).get());
            model.addAttribute("error", e.getMessage());
            return "screenings/form";
        }
        return "redirect:/festivals/" + id;
    }
}
