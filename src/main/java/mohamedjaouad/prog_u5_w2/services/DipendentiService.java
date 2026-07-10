package mohamedjaouad.prog_u5_w2.services;

import lombok.extern.slf4j.Slf4j;
import mohamedjaouad.prog_u5_w2.entities.Dipendente;
import mohamedjaouad.prog_u5_w2.repositories.DipendentiRepository;
import org.springframework.stereotype.Service;

import java.util.List;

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
}
