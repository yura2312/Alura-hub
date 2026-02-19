package com.forumhub.api.security;

import com.auth0.jwt.JWT;
import com.auth0.jwt.algorithms.Algorithm;
import com.auth0.jwt.interfaces.DecodedJWT;
import lombok.Getter;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.util.Date;

@Service
@Getter
public class TokenService {

    private final String secret;
    private final Algorithm algorithm;

    public TokenService(@Value("${secret}") String secret) {
        this.secret = secret;
        this.algorithm = Algorithm.HMAC256(secret);
    }

    public String generateJWT(UserModel userModel){
            String token = JWT.create()
                    .withIssuer("api")
                    .withSubject(userModel.getUsername())
                    .withClaim("id",userModel.getId())
                    .withClaim("role", userModel.getRole().name())
                    .withExpiresAt(Instant.now().plusSeconds(300))
                    .withIssuedAt(Date.from(Instant.now()))
                    .sign(algorithm);
            return token;
    }

    public JWTData getSubject(String token){
        DecodedJWT decodedJWT = JWT.require(algorithm).build().verify(token);
        return new JWTData(
                decodedJWT.getIssuer(),
                decodedJWT.getSubject(),
                decodedJWT.getClaim("id").asLong(),
                decodedJWT.getClaim("role").asString()
                );
    }
}
