package mohamedjaouad.prog_u5_w2.payloads;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.ToString;

import java.time.LocalDate;

@Getter
@AllArgsConstructor
@ToString
public class ViaggioPayload {
    @NotBlank(message = "La destinazione e obbligatoria")
    private String destinazione;

    @NotNull(message = "La data del viaggio e obbligatoria")
    private LocalDate data;
}
