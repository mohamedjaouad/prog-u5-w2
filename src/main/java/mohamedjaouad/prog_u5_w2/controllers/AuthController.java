package mohamedjaouad.prog_u5_w2.controllers;

import mohamedjaouad.prog_u5_w2.entities.Dipendente;
import mohamedjaouad.prog_u5_w2.exceptions.ValidationException;
import mohamedjaouad.prog_u5_w2.payloads.DipendentePayload;
import mohamedjaouad.prog_u5_w2.payloads.LoginPayload;
import mohamedjaouad.prog_u5_w2.payloads.LoginResponsePayload;
import mohamedjaouad.prog_u5_w2.services.AuthService;
import mohamedjaouad.prog_u5_w2.services.DipendentiService;
import org.springframework.http.HttpStatus;
import org.springframework.validation.BindingResult;
import org.springframework.validation.FieldError;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/auth")
public class AuthController {
    private final AuthService authService;
    private final DipendentiService dipendentiService;

    public AuthController(AuthService authService, DipendentiService dipendentiService) {
        this.authService = authService;
        this.dipendentiService = dipendentiService;
    }

    @PostMapping("/login")
    public LoginResponsePayload login(@RequestBody @Validated LoginPayload body, BindingResult validationResult) {
        if (validationResult.hasErrors()) {
            List<String> errorsList = validationResult.getFieldErrors().stream()
                    .map(FieldError::getDefaultMessage)
                    .toList();
            throw new ValidationException(errorsList);
        }
        String token = this.authService.checkCredentialsAndGenerateToken(body);
        return new LoginResponsePayload(token);
    }

    @PostMapping("/register")
    @ResponseStatus(HttpStatus.CREATED)
    public Dipendente register(@RequestBody @Validated DipendentePayload body, BindingResult validationResult) {
        if (validationResult.hasErrors()) {
            List<String> errorsList = validationResult.getFieldErrors().stream()
                    .map(FieldError::getDefaultMessage)
                    .toList();
            throw new ValidationException(errorsList);
        }
        return this.dipendentiService.save(body);
    }
}
