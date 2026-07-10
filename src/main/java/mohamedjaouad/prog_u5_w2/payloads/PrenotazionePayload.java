package mohamedjaouad.prog_u5_w2.payloads;

import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.ToString;

import java.time.LocalDate;
import java.util.UUID;

@Getter
@AllArgsConstructor
@ToString
public class PrenotazionePayload {
    @NotNull(message = "id del viaggio e obbligatorio")
    private UUID viaggioId;

    @NotNull(message = "id del dipendente e obbligatorio")
    private UUID dipendenteId;

    @NotNull(message = "La data di richiesta e obbligatoria")
    private LocalDate dataRichiesta;

    private String note;
}
