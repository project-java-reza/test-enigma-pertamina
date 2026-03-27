package com.enigma.testpertamina.springboot.config;

import jakarta.servlet.*;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import org.springframework.stereotype.Component;

import java.io.IOException;

@Component
public class AuthenticationFilter implements Filter {

    @Override
    public void doFilter(ServletRequest request, ServletResponse response, FilterChain chain)
            throws IOException, ServletException {

        HttpServletRequest httpRequest = (HttpServletRequest) request;
        HttpServletResponse httpResponse = (HttpServletResponse) response;
        String path = httpRequest.getRequestURI();

        // Allow Swagger UI and Auth endpoints without authentication
        if (isPublicPath(path)) {
            chain.doFilter(request, response);
            return;
        }

        // Check if user is authenticated (has session)
        HttpSession session = httpRequest.getSession(false);
        if (session == null || session.getAttribute("authenticated") == null) {
            httpResponse.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
            httpResponse.setContentType("application/json");
            httpResponse.getWriter().write("{\"status\": 401, \"success\": false, \"message\": \"Unauthorized - Please login first\", \"data\": null}");
            return;
        }

        // User is authenticated, continue
        chain.doFilter(request, response);
    }

    private boolean isPublicPath(String path) {
        return path.contains("/swagger-ui") ||
               path.contains("/v3/api-docs") ||
               path.contains("/swagger-resources") ||
               path.contains("/webjars") ||
               path.contains("/auth/") ||
               path.equals("/") ||
               path.contains("/csrf");
    }

}
