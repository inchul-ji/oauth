package com.example.security.entrypoint;

import com.example.exception.ErrorCode;
import com.example.exception.ErrorResponse;
import com.fasterxml.jackson.databind.ObjectMapper;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.security.core.AuthenticationException;
import org.springframework.security.web.AuthenticationEntryPoint;
import org.springframework.stereotype.Component;

import java.io.IOException;

// AccessDeniedException 이 발생하면 동작함(403)
// -- 익명사용자에 의해 발생시 인증예외처리로 동작하는데,(여기로 안온다는 의미)
// -- 인증된 사용자인 경우에만 여기로 온다.

@Component
public class CustomAuthenticationEntryPoint implements AuthenticationEntryPoint {
    private final ObjectMapper objectMapper = new ObjectMapper();

    @Override
    public void commence(HttpServletRequest request,
                         HttpServletResponse response,
                         AuthenticationException authException) throws IOException {

        ErrorResponse error = ErrorResponse.of(ErrorCode.HANDLE_UNAUTHORIZED);
        String errorMessage = objectMapper.writeValueAsString(error);

        response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
        response.setCharacterEncoding("UTF-8");
        response.setContentType("application/json;charset=UTF-8");

        response.getWriter().println(errorMessage);
//        response.getWriter().write(objectMapper.writeValueAsString(Map.of(
//                "error", "UNAUTHORIZED",
//                "message", authException.getMessage()
//        )));

    }
}
