package com.enigma.testpertamina.springboot.service.app;

import com.enigma.testpertamina.springboot.model.app.SimpleMap;
import com.enigma.testpertamina.springboot.model.request.LoginRequestRecord;
import jakarta.servlet.http.HttpServletRequest;

public interface AuthService {

    SimpleMap login(LoginRequestRecord request, HttpServletRequest httpRequest);

    SimpleMap logout(HttpServletRequest httpRequest);

}
