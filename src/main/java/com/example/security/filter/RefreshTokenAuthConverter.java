package com.example.security.filter;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import jakarta.servlet.http.HttpServletRequest;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.web.authentication.AuthenticationConverter;

import javax.crypto.SecretKey;
import java.io.IOException;
import java.util.List;
import java.util.Map;

public class RefreshTokenAuthConverter implements AuthenticationConverter {
    @Autowired
    private ObjectMapper om;
//    private final SecretKey secretKey;

//    public RefreshTokenAuthConverter(SecretKey secretKey) {
//        this.secretKey = secretKey;
//    }

    @Override
    public Authentication convert(HttpServletRequest request) {
        if (!"POST".equalsIgnoreCase(request.getMethod())) return null;
        if (!request.getServletPath().equals("/api/auth/refresh")) return null;
        try (var is = request.getInputStream()) {
            JsonNode n = om.readTree(is);
            String refresh = n.path("refreshToken").asText(null);
            if (refresh == null) return null;

            Claims c = Jwts.parserBuilder().setSigningKey("secretKey").build()
                    .parseClaimsJws(refresh).getBody();
            if (!"refresh".equals(c.get("typ"))) return null;

            Long userId = Long.valueOf(c.getSubject());
            // In real app: check whitelist/rotation
            // Create a simple principal-like map and let SuccessHandler issue tokens
            Map<String, Object> principal = Map.of(
                    "userId", userId
            );
            return UsernamePasswordAuthenticationToken.authenticated(principal, null, List.of());
        } catch (IOException e) {
            return null;
        }
    }
}
