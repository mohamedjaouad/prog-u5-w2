package mohamedjaouad.prog_u5_w2.services;

import mohamedjaouad.prog_u5_w2.entities.Dipendente;
import mohamedjaouad.prog_u5_w2.exceptions.UnauthorizedException;
import mohamedjaouad.prog_u5_w2.payloads.LoginPayload;
import mohamedjaouad.prog_u5_w2.security.JWTTools;
import org.springframework.stereotype.Service;

@Service
public class AuthService {
    private final DipendentiService dipendentiService;
    private final JWTTools jwtTools;

    public AuthService(DipendentiService dipendentiService, JWTTools jwtTools) {
        this.dipendentiService = dipendentiService;
        this.jwtTools = jwtTools;
    }

    public String checkCredentialsAndGenerateToken(LoginPayload body) {
        Dipendente found = this.dipendentiService.findByEmail(body.email());

        if (found.getPassword().equals(body.password())) {
            return this.jwtTools.generateToken(found);
        } else {
            throw new UnauthorizedException("credenziali sbagliate");
        }
    }
}