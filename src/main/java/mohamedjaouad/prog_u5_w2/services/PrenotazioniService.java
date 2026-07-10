package mohamedjaouad.prog_u5_w2.services;

import lombok.extern.slf4j.Slf4j;
import mohamedjaouad.prog_u5_w2.entities.Prenotazione;
import mohamedjaouad.prog_u5_w2.repositories.PrenotazioniRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@Slf4j
public class PrenotazioniService {
    private final PrenotazioniRepository prenotazioniRepository;
    private final ViaggiService viaggiService;
    private final DipendentiService dipendentiService;

    public PrenotazioniService(PrenotazioniRepository prenotazioniRepository, ViaggiService viaggiService, DipendentiService dipendentiService) {
        this.prenotazioniRepository = prenotazioniRepository;
        this.viaggiService = viaggiService;
        this.dipendentiService = dipendentiService;
    }
    public List<Prenotazione> findAll() {
        return this.prenotazioniRepository.findAll();
    }
}
