package mohamedjaouad.prog_u5_w2.services;

import lombok.extern.slf4j.Slf4j;
import mohamedjaouad.prog_u5_w2.entities.Dipendente;
import mohamedjaouad.prog_u5_w2.entities.Prenotazione;
import mohamedjaouad.prog_u5_w2.entities.Viaggio;
import mohamedjaouad.prog_u5_w2.exceptions.BadRequestException;
import mohamedjaouad.prog_u5_w2.exceptions.NotFoundException;
import mohamedjaouad.prog_u5_w2.payloads.PrenotazionePayload;
import mohamedjaouad.prog_u5_w2.repositories.PrenotazioniRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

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
    public Prenotazione save(PrenotazionePayload body) {
        Viaggio viaggio = this.viaggiService.findById(body.getViaggioId());
        Dipendente dipendente = this.dipendentiService.findById(body.getDipendenteId());

        boolean giaPrenotato = this.prenotazioniRepository
                .existsByDipendenteAndDataRichiesta(dipendente, body.getDataRichiesta());
        if (giaPrenotato) {
            throw new BadRequestException(
                    "il dipendente " + dipendente.getUsername() +
                            " ha gia una prenotazione per la data " + body.getDataRichiesta());
        }
        Prenotazione newPrenotazione = new Prenotazione(viaggio, dipendente, body.getDataRichiesta(), body.getNote());
        Prenotazione saved = this.prenotazioniRepository.save(newPrenotazione);
        log.info("Prenotazione con id " + saved.getId() + " creata");
        return saved;
    }
    public Prenotazione findById(UUID id) {
        return this.prenotazioniRepository.findById(id)
                .orElseThrow(() -> new NotFoundException(id));
    }
    public void findByIdAndDelete(UUID id) {
        Prenotazione found = this.findById(id);
        this.prenotazioniRepository.delete(found);
    }
}
