package mohamedjaouad.prog_u5_w2.services;

import com.cloudinary.Cloudinary;
import com.cloudinary.utils.ObjectUtils;
import lombok.extern.slf4j.Slf4j;
import mohamedjaouad.prog_u5_w2.entities.Dipendente;
import mohamedjaouad.prog_u5_w2.exceptions.BadRequestException;
import mohamedjaouad.prog_u5_w2.exceptions.NotFoundException;
import mohamedjaouad.prog_u5_w2.payloads.DipendentePayload;
import mohamedjaouad.prog_u5_w2.repositories.DipendentiRepository;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.List;
import java.util.Map;
import java.util.UUID;

@Slf4j
@Service
public class DipendentiService {
    private final DipendentiRepository dipendentiRepository;
    private final Cloudinary cloudinary;
    private final PasswordEncoder bcrypt;

    public DipendentiService(DipendentiRepository dipendentiRepository, Cloudinary cloudinary, PasswordEncoder bcrypt) {
        this.dipendentiRepository = dipendentiRepository;
        this.cloudinary = cloudinary;
        this.bcrypt = bcrypt;
    }
    public List<Dipendente> findAll() {
        return this.dipendentiRepository.findAll();
    }
    public Dipendente save(DipendentePayload body) {
        if (this.dipendentiRepository.existsByEmail(body.getEmail()))
            throw new BadRequestException("email " + body.getEmail() + " E gia utilizzata");

        Dipendente newDipendente = new Dipendente(
                body.getUsername(),
                body.getNome(),
                body.getCognome(),
                body.getEmail(),
                this.bcrypt.encode(body.getPassword())
        );
        Dipendente saved = this.dipendentiRepository.save(newDipendente);
        log.info("Dipendente con id " + saved.getId() + " creato");
        return saved;
    }
    public Dipendente findById(UUID id) {
        return this.dipendentiRepository.findById(id)
                .orElseThrow(() -> new NotFoundException(id));
    }
    public Dipendente findByIdAndUpdate(UUID id, DipendentePayload body) {
        Dipendente found = this.findById(id);
        found.setUsername(body.getUsername());
        found.setNome(body.getNome());
        found.setCognome(body.getCognome());
        found.setEmail(body.getEmail());
        return this.dipendentiRepository.save(found);
    }
    public Dipendente findByEmail(String email) {
        return this.dipendentiRepository.findByEmail(email)
                .orElseThrow(() -> new NotFoundException("il dipendente con email " + email + " non e stato trovato"));
    }

    public void findByIdAndDelete(UUID id) {
        Dipendente found = this.findById(id);
        this.dipendentiRepository.delete(found);
    }
    public Dipendente uploadAvatar(UUID id, MultipartFile file) {
        Dipendente found = this.findById(id);
        try {
            Map uploadResult = this.cloudinary.uploader().upload(file.getBytes(), ObjectUtils.emptyMap());
            String url = (String) uploadResult.get("url");
            found.setAvatarUrl(url);
            return this.dipendentiRepository.save(found);
        } catch (IOException e) {
            throw new BadRequestException("errore durante upload del img");
        }
    }
}
