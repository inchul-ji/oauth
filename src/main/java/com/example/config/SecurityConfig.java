package com.example.config;

import com.example.security.converters.ProviderUserConverter;
import com.example.security.converters.ProviderUserRequest;
import com.example.security.entrypoint.CustomAuthenticationEntryPoint;
import com.example.security.filter.JsonUsernamePasswordAuthenticationConverter;
import com.example.security.filter.JwtAuthorizationFilter;
import com.example.security.filter.JwtExceptionHandlerFilter;
import com.example.security.filter.RefreshTokenAuthConverter;
import com.example.security.handler.AuthFailureHandler;
import com.example.security.handler.CustomAccessDeniedHandler;
import com.example.security.handler.JwtIssueSuccessHandler;
import com.example.security.model.ProviderUser;
import com.example.security.oauth2.OAuth2LoginFailureHandler;
import com.example.security.oauth2.OAuth2LoginSuccessHandler;
import com.example.security.service.CustomOAuth2UserService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.autoconfigure.security.servlet.PathRequest;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.annotation.web.configuration.WebSecurityCustomizer;
import org.springframework.security.config.annotation.web.configurers.AbstractHttpConfigurer;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.AuthenticationFilter;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;
import org.springframework.security.web.servlet.util.matcher.MvcRequestMatcher;
import org.springframework.web.cors.CorsConfigurationSource;
import org.springframework.web.servlet.handler.HandlerMappingIntrospector;

import static org.springframework.security.config.http.SessionCreationPolicy.STATELESS;

@Slf4j
@Configuration
@EnableWebSecurity
@RequiredArgsConstructor
public class SecurityConfig {


    private final CustomOAuth2UserService oAuth2UserService;
    private final OAuth2LoginSuccessHandler oAuth2SuccessHandler;
    private final OAuth2LoginFailureHandler oAuth2FailureHandler;
    private final AuthFailureHandler authFailureHandler;
    private final JwtIssueSuccessHandler jwtIssueSuccessHandler;
//    private final SecretKey secretKey; // from JwtConfig
    private final CustomAuthenticationEntryPoint customAuthenticationEntryPoint;
    private final CustomAccessDeniedHandler customAccessDeniedHandler;

    private final CorsConfigurationSource corsConfigurationSource;

//    private final AuthenticationManager authenticationManager;
    private final HandlerMappingIntrospector introspector;

    private final ProviderUserConverter<ProviderUserRequest, ProviderUser> providerUserConverter;

    // 1) AuthenticationManager 빈 등록 (UserDetailsService/PasswordEncoder가 이미 빈으로 있어야 함)
    @Bean
    public AuthenticationManager authenticationManager(AuthenticationConfiguration config) throws Exception {
        return config.getAuthenticationManager();
    }

    @Bean
    SecurityFilterChain securityFilterChain(HttpSecurity http,
                                            AuthenticationManager authenticationManager) throws Exception {
        http
                .formLogin(AbstractHttpConfigurer::disable) // form 로그인 비활성화
                .httpBasic(AbstractHttpConfigurer::disable) // basic 인증 비활성화
                .csrf(AbstractHttpConfigurer::disable)
                .cors(cors -> cors.configurationSource(corsConfigurationSource))
                .sessionManagement(sm -> sm.sessionCreationPolicy(STATELESS))
                .exceptionHandling(exception -> exception
                        .authenticationEntryPoint(customAuthenticationEntryPoint)
                        .accessDeniedHandler(customAccessDeniedHandler))

                .authorizeHttpRequests(auth -> auth
                        .anyRequest().permitAll()
                )
                .addFilterBefore(new JwtExceptionHandlerFilter(customAuthenticationEntryPoint, customAccessDeniedHandler), UsernamePasswordAuthenticationFilter.class)
                .addFilterBefore(new JwtAuthorizationFilter(providerUserConverter), UsernamePasswordAuthenticationFilter.class)
                .addFilterBefore(getJsonLoginFilter(authenticationManager), UsernamePasswordAuthenticationFilter.class)
                .addFilterBefore(getRefreshTokenFilter(authenticationManager), UsernamePasswordAuthenticationFilter.class)
                .oauth2Login(oauth -> oauth
                        .userInfoEndpoint(ui -> ui.userService(oAuth2UserService))
                        .successHandler(oAuth2SuccessHandler)
                        .failureHandler(oAuth2FailureHandler)
                );

        return http.build();
    }

    private AuthenticationFilter getJsonLoginFilter(AuthenticationManager authenticationManager) {
        AuthenticationFilter jsonLoginFilter = new AuthenticationFilter(
                authenticationManager,
                new JsonUsernamePasswordAuthenticationConverter());
        jsonLoginFilter.setRequestMatcher(new MvcRequestMatcher(introspector, "/api/auth/login"));
        jsonLoginFilter.setSuccessHandler(jwtIssueSuccessHandler);
        jsonLoginFilter.setFailureHandler(authFailureHandler);
        return jsonLoginFilter;
    }

    private AuthenticationFilter getRefreshTokenFilter(AuthenticationManager authenticationManager) {
        AuthenticationFilter refreshFilter = new AuthenticationFilter(
                authenticationManager,
                new RefreshTokenAuthConverter());
        refreshFilter.setRequestMatcher(new MvcRequestMatcher(introspector, "/api/auth/refresh"));
        refreshFilter.setSuccessHandler(jwtIssueSuccessHandler);
        refreshFilter.setFailureHandler(authFailureHandler);
        return refreshFilter;
    }


    @Bean
    public WebSecurityCustomizer webSecurityCustomizer(@Value("${spring.security.debug}") boolean debugMode) {
        log.debug(">>>> Spring Security debugMode: [{}]", debugMode);
        return (web) -> web.ignoring()
                .requestMatchers(PathRequest.toH2Console()) // h2-console 접근
                .requestMatchers(PathRequest.toStaticResources().atCommonLocations()) // static files 접근
                .and()
                .debug(debugMode)
                ;
    }


}
