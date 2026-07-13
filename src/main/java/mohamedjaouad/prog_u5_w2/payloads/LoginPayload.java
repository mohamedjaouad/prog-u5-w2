package mohamedjaouad.prog_u5_w2.payloads;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;

public record LoginPayload(
        @NotBlank(message = "email e obbligatoria")
        @Email(message = "email deve essere in un formato valido")
        String email,

        @NotBlank(message = "la password e obbligatoria")
        String password
) {}
