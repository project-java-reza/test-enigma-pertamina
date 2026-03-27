package com.enigma.testpertamina.springboot.service.app.impl;

import com.enigma.testpertamina.springboot.model.app.SimpleMap;
import com.enigma.testpertamina.springboot.model.request.LoginRequestRecord;
import com.enigma.testpertamina.springboot.service.app.AuthService;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpSession;
import org.springframework.stereotype.Service;

@Service
public class AuthServiceImpl implements AuthService {

    private static final String HARDCODED_USERNAME = "admin";
    private static final String HARDCODED_PASSWORD = "admin";

    @Override
    public SimpleMap login(LoginRequestRecord request, HttpServletRequest httpRequest) {
        if (!HARDCODED_USERNAME.equals(request.username()) || !HARDCODED_PASSWORD.equals(request.password())) {
            throw new RuntimeException("Username atau password salah");
        }

        // Create session
        HttpSession session = httpRequest.getSession(true);
        session.setAttribute("authenticated", true);
        session.setAttribute("username", request.username());
        session.setAttribute("loginTime", System.currentTimeMillis());

        SimpleMap result = new SimpleMap();
        result.put("message", "Login berhasil");
        result.put("username", request.username());
        result.put("sessionId", session.getId());
        return result;
    }

    @Override
    public SimpleMap logout(HttpServletRequest httpRequest) {
        HttpSession session = httpRequest.getSession(false);
        if (session != null) {
            session.invalidate();
        }

        SimpleMap result = new SimpleMap();
        result.put("message", "Logout berhasil");
        return result;
    }
}
