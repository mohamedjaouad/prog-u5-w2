package mohamedjaouad.prog_u5_w2.controllers;

import mohamedjaouad.prog_u5_w2.entities.Prenotazione;
import mohamedjaouad.prog_u5_w2.exceptions.ValidationException;
import mohamedjaouad.prog_u5_w2.payloads.PrenotazionePayload;
import mohamedjaouad.prog_u5_w2.services.PrenotazioniService;
import org.springframework.http.HttpStatus;
import org.springframework.validation.BindingResult;
import org.springframework.validation.FieldError;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/prenotazioni")
public class PrenotazioniController {
    private final PrenotazioniService prenotazioniService;

    public PrenotazioniController(PrenotazioniService prenotazioniService) {
        this.prenotazioniService = prenotazioniService;
    }

    @GetMapping
    public List<Prenotazione> findAll() {
        return this.prenotazioniService.findAll();
    }
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Prenotazione create(@RequestBody @Validated PrenotazionePayload body, BindingResult validationResult) {
        if (validationResult.hasErrors()) {
            List<String> errorsList = validationResult.getFieldErrors().stream()
                    .map(FieldError::getDefaultMessage)
                    .toList();
            throw new ValidationException(errorsList);
        }
        return this.prenotazioniService.save(body);
    }
    @GetMapping("/{id}")
    public Prenotazione findById(@PathVariable UUID id) {
        return this.prenotazioniService.findById(id);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable UUID id) {
        this.prenotazioniService.findByIdAndDelete(id);
    }
}