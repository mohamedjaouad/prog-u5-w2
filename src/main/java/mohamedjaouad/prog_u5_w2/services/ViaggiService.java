package mohamedjaouad.prog_u5_w2.services;

import lombok.extern.slf4j.Slf4j;
import mohamedjaouad.prog_u5_w2.Enum.StatoViaggio;
import mohamedjaouad.prog_u5_w2.entities.Viaggio;
import mohamedjaouad.prog_u5_w2.exceptions.NotFoundException;
import mohamedjaouad.prog_u5_w2.payloads.ViaggioPayload;
import mohamedjaouad.prog_u5_w2.repositories.ViaggiRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Slf4j
@Service
public class ViaggiService {
    private final ViaggiRepository viaggiRepository;

    public ViaggiService(ViaggiRepository viaggiRepository) {
        this.viaggiRepository = viaggiRepository;
    }
    public List<Viaggio> findAll() {
        return this.viaggiRepository.findAll();
    }
    public Viaggio save(ViaggioPayload body) {
        Viaggio newViaggio = new Viaggio(
                body.getDestinazione(),
                body.getData());
        Viaggio saved = this.viaggiRepository.save(newViaggio);
        log.info("viaggio con id " + saved.getId() + " creato");
        return saved;
    }
    public Viaggio findById(UUID id) {
        return this.viaggiRepository.findById(id)
                .orElseThrow(() -> new NotFoundException(id));
    }
    public Viaggio findByIdAndUpdate(UUID id, ViaggioPayload body) {
        Viaggio found = this.findById(id);
        found.setDestinazione(body.getDestinazione());
        found.setData(body.getData());
        return this.viaggiRepository.save(found);
    }

    public void findByIdAndDelete(UUID id) {
        Viaggio found = this.findById(id);
        this.viaggiRepository.delete(found);
    }

    public Viaggio updateStato(UUID id, StatoViaggio nuovoStato) {
        Viaggio found = this.findById(id);
        found.setStato(nuovoStato);
        return this.viaggiRepository.save(found);
    }
}
