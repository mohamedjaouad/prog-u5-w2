package mohamedjaouad.prog_u5_w2.payloads;

import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Getter;
import mohamedjaouad.prog_u5_w2.Enum.StatoViaggio;

@Getter
@AllArgsConstructor
public class StatoUpdatePayload {
    @NotNull(message = "lo stato e obbligatorio")
    private StatoViaggio stato;
}
