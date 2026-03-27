package com.enigma.testpertamina.springboot.controller.app;

import com.enigma.testpertamina.springboot.model.request.LoginRequestRecord;
import com.enigma.testpertamina.springboot.model.response.BaseResponse;
import com.enigma.testpertamina.springboot.service.app.AuthService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.servlet.http.HttpServletRequest;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("auth")
@RequiredArgsConstructor
@Tag(name = "Authentication", description = "API untuk autentikasi user")
public class AuthController {

    private final AuthService authService;

    @PostMapping("login")
    @Operation(summary = "Login ke sistem", description = "Login dengan username dan password hardcoded (admin/admin). Session akan dibuat setelah login berhasil.")
    public BaseResponse<?> login(
            @Parameter(description = "Credential login", required = true)
            @RequestBody LoginRequestRecord request,
            HttpServletRequest httpRequest) {
        return BaseResponse.ok("Login berhasil", authService.login(request, httpRequest));
    }

    @PostMapping("logout")
    @Operation(summary = "Logout dari sistem", description = "Logout user dari sistem dan hapus session")
    public BaseResponse<?> logout(HttpServletRequest httpRequest) {
        return BaseResponse.ok("Logout berhasil", authService.logout(httpRequest));
    }
}
