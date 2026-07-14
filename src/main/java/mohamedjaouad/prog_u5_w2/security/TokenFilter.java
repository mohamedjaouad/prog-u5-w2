package mohamedjaouad.prog_u5_w2.security;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import mohamedjaouad.prog_u5_w2.entities.Dipendente;
import mohamedjaouad.prog_u5_w2.exceptions.UnauthorizedException;
import mohamedjaouad.prog_u5_w2.services.DipendentiService;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;
import org.springframework.util.AntPathMatcher;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;
import java.util.UUID;

@Component
public class TokenFilter extends OncePerRequestFilter {
    private final JWTTools jwtTools;
    private final DipendentiService dipendentiService;

    public TokenFilter(JWTTools jwtTools, DipendentiService dipendentiService) {
        this.jwtTools = jwtTools;
        this.dipendentiService = dipendentiService;
    }

    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain) throws ServletException, IOException {
        String authHeader = request.getHeader("Authorization");
        if (authHeader == null || !authHeader.startsWith("Bearer "))
            throw new UnauthorizedException("inserire il token nell authorization header nel formato Bearer ");

        String accessToken = authHeader.replace("Bearer ", "");
        this.jwtTools.verifyToken(accessToken);
        UUID dipendenteId = this.jwtTools.extractIdFromToken(accessToken);
        Dipendente authenticatedDipendente = this.dipendentiService.findById(dipendenteId);

        Authentication authentication = new UsernamePasswordAuthenticationToken(
                authenticatedDipendente, null, authenticatedDipendente.getAuthorities());
        SecurityContextHolder.getContext().setAuthentication(authentication);
        filterChain.doFilter(request, response);
    }

    @Override
    protected boolean shouldNotFilter(HttpServletRequest request) throws ServletException {
        return new AntPathMatcher().match("/auth/**", request.getServletPath());
    }
}
