package com.example.security.oauth2;

import com.fasterxml.jackson.databind.ObjectMapper;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.Authentication;
import org.springframework.security.oauth2.core.user.OAuth2User;
import org.springframework.security.web.authentication.AuthenticationSuccessHandler;
import org.springframework.stereotype.Component;

import java.io.IOException;

@Component
@RequiredArgsConstructor
public class OAuth2LoginSuccessHandler implements AuthenticationSuccessHandler {
//    private final JwtIssuer issuer;
    private final ObjectMapper om;

    @Override
    public void onAuthenticationSuccess(HttpServletRequest request, HttpServletResponse response, Authentication authentication) throws IOException {
        OAuth2User ou = (OAuth2User) authentication.getPrincipal();
//        var principal = (com.example.security.AppPrincipal) ou.getAttributes().get("principal");
//    var principal = (com.example.security.AppPrincipal) ou.getAttributes();

//        var tokens = issuer.issue(principal);

//        response.setContentType("application/json");
//        response.getWriter().write(om.writeValueAsString(tokens));

        response.getWriter().write("onAuthenticationSuccess");
    }
}
