package mohamedjaouad.prog_u5_w2.services;

import lombok.extern.slf4j.Slf4j;
import mohamedjaouad.prog_u5_w2.entities.Viaggio;
import mohamedjaouad.prog_u5_w2.repositories.ViaggiRepository;
import org.springframework.stereotype.Service;

import java.util.List;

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
}
