package com.example.security.filter;

import com.example.security.converters.ProviderUserConverter;
import com.example.security.converters.ProviderUserRequest;
import com.example.security.model.PrincipalUser;
import com.example.security.model.ProviderUser;
import com.example.security.model.User;
import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jws;
import io.jsonwebtoken.Jwts;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.authority.AuthorityUtils;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.util.StringUtils;
import org.springframework.web.filter.OncePerRequestFilter;

import javax.crypto.SecretKey;
import java.io.IOException;
import java.util.List;

@RequiredArgsConstructor
public class JwtAuthorizationFilter extends OncePerRequestFilter {

//    private final SecretKey secretKey;
    private final ProviderUserConverter<ProviderUserRequest, ProviderUser> providerUserConverter;

//    public JwtAuthorizationFilter(SecretKey secretKey, ProviderUserConverter<ProviderUserRequest, ProviderUser> providerUserConverter) {
//        this.secretKey = secretKey;
//        this.providerUserConverter = providerUserConverter;
//    }

    @Override
    protected void doFilterInternal(HttpServletRequest req, HttpServletResponse res, FilterChain chain)
            throws ServletException, IOException {

        String auth = req.getHeader("Authorization");
        if (StringUtils.hasText(auth) && auth.startsWith("Bearer ")) {
            String token = auth.substring(7);
            try {
//                Jws<Claims> jws = Jwts.parserBuilder().setSigningKey(secretKey).build().parseClaimsJws(token);
//                Claims c = jws.getBody();
//                Long userId = Long.valueOf(c.getSubject());
//                String email = c.get("email", String.class);
//                List<String> roles = c.get("roles", List.class);
//                String provider = c.get("provider", String.class);

                User user = User.builder()
                        .id("1")
                        .username("icji")
                        .password("{noop}1234")
                        .authorities(AuthorityUtils.createAuthorityList("ROLE_USER"))
                        .email("icji@gmail.com")
                        .build();

                ProviderUserRequest providerUserRequest = new ProviderUserRequest(user);

                ProviderUser providerUser = providerUserConverter.convert(providerUserRequest);
                new PrincipalUser(providerUser);

//                AppPrincipal appPrincipal = new AppPrincipal(
//                        userId, email, new HashSet<>(roles), SocialType.valueOf(provider), null, Map.of()
//                );
                var authToken = UsernamePasswordAuthenticationToken.authenticated(providerUser, null, null);
                SecurityContextHolder.getContext().setAuthentication(authToken);
            } catch (Exception ex) {
                // Invalid token => clear context and continue; EntryPoint will handle if endpoint needs auth
                SecurityContextHolder.clearContext();
            }
        }

        chain.doFilter(req, res);
    }
}
