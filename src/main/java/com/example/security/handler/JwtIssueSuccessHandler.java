package com.example.security.handler;

import com.fasterxml.jackson.databind.ObjectMapper;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.Authentication;
import org.springframework.security.web.authentication.AuthenticationSuccessHandler;
import org.springframework.stereotype.Component;

import java.io.IOException;

@Component
@RequiredArgsConstructor
public class JwtIssueSuccessHandler implements AuthenticationSuccessHandler {
//    private final JwtIssuer issuer;
    private final ObjectMapper objectMapper;

    @Override
    public void onAuthenticationSuccess(HttpServletRequest req, HttpServletResponse res, Authentication auth) throws IOException {
        Object principal = auth.getPrincipal();
//        AppPrincipal appPrincipal;
//        if (principal instanceof AppPrincipal ap) {
//            appPrincipal = ap;
//        } else if (principal instanceof OAuth2User oAuth2User) {
//            appPrincipal = (AppPrincipal) oAuth2User.getAttributes().get("principal");
//        } else if (principal instanceof java.util.Map<?, ?> map && map.containsKey("userId")) {
//             refresh path simple principal
//            Long uid = ((Number) map.get("userId")).longValue();
//            appPrincipal = new AppPrincipal(uid, "unknown@example.com", java.util.Set.of("ROLE_USER"), SocialType.NONE, null, java.util.Map.of());
//        } else {
//            throw new IllegalStateException("Unsupported principal type: " + principal.getClass());
//        }

//        var tokens = issuer.issue(appPrincipal);
//        res.setContentType("application/json");
//        res.getWriter().write(om.writeValueAsString(tokens));
        res.getWriter().write("JwtIssueSuccessHandler onAuthenticationSuccess");
    }
}
