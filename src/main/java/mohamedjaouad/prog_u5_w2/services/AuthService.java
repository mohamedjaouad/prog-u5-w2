package mohamedjaouad.prog_u5_w2.services;

import mohamedjaouad.prog_u5_w2.entities.Dipendente;
import mohamedjaouad.prog_u5_w2.exceptions.UnauthorizedException;
import mohamedjaouad.prog_u5_w2.payloads.LoginPayload;
import mohamedjaouad.prog_u5_w2.security.JWTTools;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class AuthService {
    private final DipendentiService dipendentiService;
    private final JWTTools jwtTools;
    private final PasswordEncoder bcrypt;

    public AuthService(DipendentiService dipendentiService, JWTTools jwtTools, PasswordEncoder bcrypt) {
        this.dipendentiService = dipendentiService;
        this.jwtTools = jwtTools;
        this.bcrypt = bcrypt;
    }

    public String checkCredentialsAndGenerateToken(LoginPayload body) {
        Dipendente found = this.dipendentiService.findByEmail(body.email());

        if (this.bcrypt.matches(body.password(), found.getPassword())) {
            return this.jwtTools.generateToken(found);
        } else {
            throw new UnauthorizedException("Credenziali sbagliate");
        }
    }
}