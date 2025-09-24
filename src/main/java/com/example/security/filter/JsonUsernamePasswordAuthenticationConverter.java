package com.example.security.filter;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.web.authentication.AuthenticationConverter;

import java.io.IOException;

public class JsonUsernamePasswordAuthenticationConverter implements AuthenticationConverter {
    private final ObjectMapper om = new ObjectMapper();

    @Override
    public Authentication convert(HttpServletRequest request) {
        if (!"POST".equalsIgnoreCase(request.getMethod())) return null;
        try (var is = request.getInputStream()) {
            JsonNode n = om.readTree(is);
            String username = n.path("username").asText(null);
            String password = n.path("password").asText(null);
            if (username == null || password == null) return null;
            return UsernamePasswordAuthenticationToken.unauthenticated(username, password);
        } catch (IOException e) {
            return null;
        }
    }
}
