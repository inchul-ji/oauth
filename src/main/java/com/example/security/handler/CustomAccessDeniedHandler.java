package com.example.security.handler;

import com.example.exception.ErrorCode;
import com.example.exception.ErrorResponse;
import com.fasterxml.jackson.databind.ObjectMapper;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.security.web.access.AccessDeniedHandler;
import org.springframework.stereotype.Component;

import java.io.IOException;

@Component
@RequiredArgsConstructor
public class CustomAccessDeniedHandler implements AccessDeniedHandler {

    // AccessDeniedException 이 발생하면 동작함(403)
    // -- 익명사용자에 의해 발생시 인증예외처리로 동작하는데,(여기로 안온다는 의미)
    // -- 인증된 사용자인 경우에만 여기로 온다.
    private final ObjectMapper objectMapper;

    @Override
    public void handle(HttpServletRequest request, HttpServletResponse response, AccessDeniedException accessDeniedException) throws IOException, ServletException {
        ErrorResponse error = ErrorResponse.of(ErrorCode.HANDLE_UNAUTHORIZED);
        String errorMessage = objectMapper.writeValueAsString(error);

        response.setContentType("application/json;charset=UTF-8");
        response.setStatus(HttpServletResponse.SC_FORBIDDEN); //403
        response.getWriter().println(errorMessage);
    }
}
