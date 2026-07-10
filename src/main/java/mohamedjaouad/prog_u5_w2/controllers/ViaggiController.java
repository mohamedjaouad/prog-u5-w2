package mohamedjaouad.prog_u5_w2.controllers;

import mohamedjaouad.prog_u5_w2.entities.Viaggio;
import mohamedjaouad.prog_u5_w2.exceptions.ValidationException;
import mohamedjaouad.prog_u5_w2.payloads.StatoUpdatePayload;
import mohamedjaouad.prog_u5_w2.payloads.ViaggioPayload;
import mohamedjaouad.prog_u5_w2.services.ViaggiService;
import org.springframework.http.HttpStatus;
import org.springframework.validation.BindingResult;
import org.springframework.validation.FieldError;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/viaggi")
public class ViaggiController {
    private final ViaggiService viaggiService;

    public ViaggiController(ViaggiService viaggiService) {
        this.viaggiService = viaggiService;
    }

    @GetMapping
    public List<Viaggio> findAll() {
        return this.viaggiService.findAll();
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Viaggio create(@RequestBody @Validated ViaggioPayload body, BindingResult validationResult) {
        if (validationResult.hasErrors()) {
            List<String> errorsList = validationResult.getFieldErrors().stream()
                    .map(FieldError::getDefaultMessage)
                    .toList();
            throw new ValidationException(errorsList);
        }
        return this.viaggiService.save(body);
    }
    @GetMapping("/{id}")
    public Viaggio findById(@PathVariable UUID id) {
        return this.viaggiService.findById(id);
    }
    @PutMapping("/{id}")
    public Viaggio update(@PathVariable UUID id, @RequestBody @Validated ViaggioPayload body, BindingResult validationResult) {
        if (validationResult.hasErrors()) {
            List<String> errorsList = validationResult.getFieldErrors().stream()
                    .map(FieldError::getDefaultMessage)
                    .toList();
            throw new ValidationException(errorsList);
        }
        return this.viaggiService.findByIdAndUpdate(id, body);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable UUID id) {
        this.viaggiService.findByIdAndDelete(id);
    }

    @PatchMapping("/{id}/stato")
    public Viaggio updateStato(@PathVariable UUID id, @RequestBody @Validated StatoUpdatePayload body, BindingResult validationResult) {
        if (validationResult.hasErrors()) {
            List<String> errorsList = validationResult.getFieldErrors().stream()
                    .map(FieldError::getDefaultMessage)
                    .toList();
            throw new ValidationException(errorsList);
        }
        return this.viaggiService.updateStato(id, body.getStato());
    }
}
