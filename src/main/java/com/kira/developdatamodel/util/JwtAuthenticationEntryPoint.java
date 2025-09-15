package com.kira.developdatamodel.util;

import io.jsonwebtoken.io.IOException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.security.core.AuthenticationException;
import org.springframework.security.web.AuthenticationEntryPoint;
import org.springframework.stereotype.Component;

@Component
public class JwtAuthenticationEntryPoint implements AuthenticationEntryPoint {

    @Override
    public void commence(HttpServletRequest request, HttpServletResponse response,
                         AuthenticationException authException) throws IOException {
        response.setContentType("application/json;charset=UTF-8"); // 增加UTF-8编码
        response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);

        // 异常信息可能包含中文，统一用UTF-8编码
        String message = authException.getMessage() != null ? authException.getMessage() : "未授权访问，请先登录";
        String jsonResponse = String.format("{\"status\": 401, \"message\": \"%s\", \"data\": null}", message);
        try {
            response.getWriter().write(jsonResponse);
        } catch (java.io.IOException e) {
            throw new RuntimeException(e);
        }
    }
}
