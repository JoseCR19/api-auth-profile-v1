package pe.nttdata.apps.auth.security;

import io.smallrye.jwt.build.Jwt;
import jakarta.enterprise.context.ApplicationScoped;
import pe.nttdata.apps.auth.entity.UserAccount;

import java.time.Duration;
import java.util.Set;

@ApplicationScoped
public class JwtService {

    private static final String ISSUER = "api-auth-profile-v1";
    private static final Duration TOKEN_DURATION = Duration.ofHours(1);

    public String generateToken(UserAccount userAccount) {
        return Jwt.issuer(ISSUER)
                .subject(userAccount.documentNumber)
                .groups(Set.of("PATIENT"))
                .claim("documentNumber", userAccount.documentNumber)
                .claim("fullName", userAccount.fullName)
                .claim("email", userAccount.email)
                .expiresIn(TOKEN_DURATION)
                .sign();
    }

    public Long expiresIn() {
        return TOKEN_DURATION.toSeconds();
    }
}