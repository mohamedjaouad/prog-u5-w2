package mohamedjaouad.prog_u5_w2.services;

import lombok.extern.slf4j.Slf4j;
import mohamedjaouad.prog_u5_w2.entities.Dipendente;
import mohamedjaouad.prog_u5_w2.exceptions.BadRequestException;
import mohamedjaouad.prog_u5_w2.exceptions.NotFoundException;
import mohamedjaouad.prog_u5_w2.payloads.DipendentePayload;
import mohamedjaouad.prog_u5_w2.repositories.DipendentiRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Slf4j
@Service
public class DipendentiService {
    private final DipendentiRepository dipendentiRepository;

    public DipendentiService(DipendentiRepository dipendentiRepository) {
        this.dipendentiRepository = dipendentiRepository;
    }
    public List<Dipendente> findAll() {
        return this.dipendentiRepository.findAll();
    }
    public Dipendente save(DipendentePayload body) {
        if (this.dipendentiRepository.existsByEmail(body.getEmail()))
            throw new BadRequestException("email " + body.getEmail() + " e gia utilizzata");

        Dipendente newDipendente = new Dipendente(
                body.getUsername(),
                body.getNome(),
                body.getCognome(),
                body.getEmail()
        );
        Dipendente saved = this.dipendentiRepository.save(newDipendente);
        log.info("dipendente con id " + saved.getId() + " creato");
        return saved;
    }
    public Dipendente findById(UUID id) {
        return this.dipendentiRepository.findById(id)
                .orElseThrow(() -> new NotFoundException(id));
    }
}
