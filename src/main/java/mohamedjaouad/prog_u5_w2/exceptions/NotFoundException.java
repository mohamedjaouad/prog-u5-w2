package mohamedjaouad.prog_u5_w2.exceptions;

import java.util.UUID;

public class NotFoundException extends RuntimeException {
    public NotFoundException(UUID id) {
        super("la risorsa con id " + id + " non e stata trovata");
    }
    public NotFoundException(String message) {
        super(message);
    }
}
