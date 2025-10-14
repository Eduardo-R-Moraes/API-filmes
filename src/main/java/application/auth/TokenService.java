package application.auth;

import java.time.Instant;
import java.time.LocalDateTime;
import java.time.ZoneOffset;

import org.springframework.stereotype.Service;

import com.auth0.jwt.JWT;
import com.auth0.jwt.algorithms.Algorithm;
import com.auth0.jwt.exceptions.JWTCreationException;

@Service
public class TokenService {
    private String tokenKey = "123456789"; // Normalmente é gerada aleatoriamente e pode estar no dotenv ou application properties.

    private Instant expirationDate() {
        return LocalDateTime.now().plusHours(2).toInstant(ZoneOffset.of("-03:00"));
    }

    public String generateToken(Usuario usuario) {
        try {
            Algorithm algorithm = Algorithm.HMAC256(tokenKey);
            return JWT.create()
                    .withIssuer("Filmes API")
                    .withSubject(usuario.getNomeDeUsuario())
                    .withExpiresAt(this.expirationDate())
                    .sign(algorithm);
        } catch(JWTCreationException Exception) {
            throw new RuntimeException("Erro ao gerar o token.");
        }
    }
}
