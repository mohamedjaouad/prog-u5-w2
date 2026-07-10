package mohamedjaouad.prog_u5_w2.payloads;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.ToString;

@Getter
@AllArgsConstructor
@ToString
public class DipendentePayload {
    @NotBlank(message = "Lo username e obbligatorio")
    private String username;

    @NotBlank(message = "il nome e obbligatorio")
    private String nome;

    @NotBlank(message = "il cognome e obbligatorio")
    private String cognome;

    @NotBlank(message = "email e obbligatoria")
    @Email(message = "email deve essere in un formato valido")
    private String email;
}
