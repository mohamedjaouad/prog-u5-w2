package mohamedjaouad.prog_u5_w2.controllers;

import mohamedjaouad.prog_u5_w2.entities.Dipendente;
import mohamedjaouad.prog_u5_w2.exceptions.ValidationException;
import mohamedjaouad.prog_u5_w2.payloads.DipendentePayload;
import mohamedjaouad.prog_u5_w2.services.DipendentiService;
import org.springframework.http.HttpStatus;
import org.springframework.validation.BindingResult;
import org.springframework.validation.FieldError;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/dipendenti")
public class DipendentiController {
    private final DipendentiService dipendentiService;

    public DipendentiController(DipendentiService dipendentiService) {
        this.dipendentiService = dipendentiService;
    }
    @GetMapping
    public List<Dipendente> findAll() {
        return this.dipendentiService.findAll();
    }
//    @PostMapping
//    @ResponseStatus(HttpStatus.CREATED)
//    public Dipendente create(@RequestBody @Validated DipendentePayload body, BindingResult validationResult) {
//        if (validationResult.hasErrors()) {
//            List<String> errorsList = validationResult.getFieldErrors().stream()
//                    .map(FieldError::getDefaultMessage)
//                    .toList();
//            throw new ValidationException(errorsList);
//        }
//        return this.dipendentiService.save(body);
//    }
    @GetMapping("/{id}")
    public Dipendente findById(@PathVariable UUID id) {
        return this.dipendentiService.findById(id);
    }
    @PutMapping("/{id}")
    public Dipendente update(@PathVariable UUID id, @RequestBody @Validated DipendentePayload body, BindingResult validationResult) {
        if (validationResult.hasErrors()) {
            List<String> errorsList = validationResult.getFieldErrors().stream()
                    .map(FieldError::getDefaultMessage)
                    .toList();
            throw new ValidationException(errorsList);
        }
        return this.dipendentiService.findByIdAndUpdate(id, body);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable UUID id) {
        this.dipendentiService.findByIdAndDelete(id);
    }
    @PatchMapping("/{id}/avatar")
    public Dipendente uploadAvatar(@PathVariable UUID id, @RequestParam("avatar") MultipartFile file) {
        return this.dipendentiService.uploadAvatar(id, file);
    }

}
