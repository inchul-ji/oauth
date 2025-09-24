package com.example.security.filter;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.security.authentication.InsufficientAuthenticationException;
import org.springframework.security.core.AuthenticationException;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.web.AuthenticationEntryPoint;
import org.springframework.security.web.access.AccessDeniedHandler;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;

//public class JwtExceptionHandlerFilter extends OncePerRequestFilter {
//    private final ObjectMapper om = new ObjectMapper();
//
//    @Override
//    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain chain)
//            throws ServletException, IOException {
//        try {
//            chain.doFilter(request, response);
//        } catch (Exception ex) {
//            response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
//            response.setCharacterEncoding("UTF-8");
//            response.setContentType("application/json;charset=UTF-8");
//            response.getWriter().write(om.writeValueAsString(Map.of("error", ex.getClass().getSimpleName(), "message", ex.getMessage())));
//        }
//    }
//}

public class JwtExceptionHandlerFilter extends OncePerRequestFilter {
    private final AuthenticationEntryPoint entryPoint;
    private final AccessDeniedHandler accessDeniedHandler;

    public JwtExceptionHandlerFilter(AuthenticationEntryPoint entryPoint,
                                     AccessDeniedHandler accessDeniedHandler) {
        this.entryPoint = entryPoint;
        this.accessDeniedHandler = accessDeniedHandler;
    }

    @Override
    protected void doFilterInternal(HttpServletRequest req, HttpServletResponse res, FilterChain chain)
            throws ServletException, IOException {
        try {
            chain.doFilter(req, res);
        } catch (AccessDeniedException ade) {
            SecurityContextHolder.clearContext();
            if (!res.isCommitted()) {
                accessDeniedHandler.handle(req, res, ade); // 403
            }
        } catch (AuthenticationException ae) {
            SecurityContextHolder.clearContext();
            if (!res.isCommitted()) {
                entryPoint.commence(req, res, ae); // 401
            }
        } catch (io.jsonwebtoken.JwtException | IllegalArgumentException je) {
            // JWT 서명/만료 등: AuthenticationException으로 감싸서 401 처리
            SecurityContextHolder.clearContext();
            if (!res.isCommitted()) {
                entryPoint.commence(req, res, new InsufficientAuthenticationException("Invalid JWT", je));
            }
        }
    }

    @Override
    protected boolean shouldNotFilterErrorDispatch() { return true; } // 에러 디스패치 중복 처리 방지(선택)
}
