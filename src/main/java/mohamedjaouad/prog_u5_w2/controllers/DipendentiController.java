package mohamedjaouad.prog_u5_w2.controllers;

import mohamedjaouad.prog_u5_w2.entities.Dipendente;
import mohamedjaouad.prog_u5_w2.exceptions.ValidationException;
import mohamedjaouad.prog_u5_w2.payloads.DipendentePayload;
import mohamedjaouad.prog_u5_w2.services.DipendentiService;
import org.springframework.http.HttpStatus;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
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
    @PreAuthorize("hasAuthority('ADMIN')")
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

@GetMapping("/me")
public Dipendente getOwnProfile(@AuthenticationPrincipal Dipendente authenticatedDipendente) {
    return authenticatedDipendente;
}


    @PutMapping("/me")
    public Dipendente updateOwnProfile(@AuthenticationPrincipal Dipendente authenticatedDipendente,
                                       @RequestBody @Validated DipendentePayload body,
                                       BindingResult validationResult) {
        if (validationResult.hasErrors()) {
            List<String> errorsList = validationResult.getFieldErrors().stream()
                    .map(FieldError::getDefaultMessage)
                    .toList();
            throw new ValidationException(errorsList);
        }
        return this.dipendentiService.findByIdAndUpdate(authenticatedDipendente.getId(), body);
    }


    @DeleteMapping("/me")
    public void deleteOwnProfile(@AuthenticationPrincipal Dipendente authenticatedDipendente) {
        this.dipendentiService.findByIdAndDelete(authenticatedDipendente.getId());
    }


    @PatchMapping("/me/avatar")
    public Dipendente uploadOwnAvatar(@AuthenticationPrincipal Dipendente authenticatedDipendente,
                                      @RequestParam("avatar") MultipartFile file) {
        return this.dipendentiService.uploadAvatar(authenticatedDipendente.getId(), file);
    }


    @GetMapping("/{id}")
    @PreAuthorize("hasAuthority('ADMIN')")
    public Dipendente findById(@PathVariable UUID id) {
        return this.dipendentiService.findById(id);
    }

    @PutMapping("/{id}")
    @PreAuthorize("hasAuthority('ADMIN')")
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
    @PreAuthorize("hasAuthority('ADMIN')")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable UUID id) {
        this.dipendentiService.findByIdAndDelete(id);
    }

    @PatchMapping("/{id}/avatar")
    @PreAuthorize("hasAuthority('ADMIN')")
    public Dipendente uploadAvatar(@PathVariable UUID id, @RequestParam("avatar") MultipartFile file) {
        return this.dipendentiService.uploadAvatar(id, file);
    }

}
