package com.sky.utils;

import com.auth0.jwt.JWT;
import com.auth0.jwt.algorithms.Algorithm;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.Date;
import java.util.Map;

@Component
@RequiredArgsConstructor
public class JwtUtil {

    private final String adminSecretKey;
    private final long adminTtl;
    private final String adminTokenName;

    public String genToken(Map<String, Object> claims) {
        return JWT.create()
                .withClaim(adminTokenName, claims)
                .withExpiresAt(new Date(System.currentTimeMillis() + adminTtl))
                .sign(Algorithm.HMAC256(adminSecretKey));
    }

    public Map<String, Object> parseToken(String token) {
        return JWT.require(Algorithm.HMAC256(adminSecretKey))
                .build()
                .verify(token)
                .getClaim(adminTokenName)
                .asMap();
    }
}
