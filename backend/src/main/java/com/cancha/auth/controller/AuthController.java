package com.cancha.auth.controller;

import com.cancha.auth.dto.CadastroRequest;
import com.cancha.auth.dto.LoginRequest;
import com.cancha.auth.dto.LoginResponse;
import com.cancha.auth.dto.UsuarioResponse;
import com.cancha.auth.service.AuthService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

/** Expõe login e consulta do perfil autenticado. */
@RestController
public class AuthController {

    private final AuthService service;

    public AuthController(AuthService service) {
        this.service = service;
    }

    @Operation(
            summary = "Cria uma conta de Aluno ou de Representante Escolar",
            description =
                    "O campo papel aceita ALUNO (padrão) ou REPRESENTANTE_ESCOLAR. "
                            + "ADMINISTRADOR_SISTEMA é recusado com 400. O Aluno é matriculado "
                            + "nas disciplinas de exemplo; o Representante, não.")
    @ApiResponses({
      @ApiResponse(responseCode = "201", description = "Conta criada"),
      @ApiResponse(responseCode = "400", description = "Campos inválidos"),
      @ApiResponse(responseCode = "409", description = "E-mail ou matrícula já cadastrados")
    })
    @PostMapping("/auth/cadastro")
    @ResponseStatus(HttpStatus.CREATED)
    public UsuarioResponse cadastrar(@Valid @RequestBody CadastroRequest request) {
        return service.cadastrar(request);
    }

    @Operation(summary = "Autentica a conta e retorna um token JWT com o perfil de acesso")
    @PostMapping("/auth/login")
    public LoginResponse login(@Valid @RequestBody LoginRequest request) {
        return service.login(request);
    }

    @Operation(summary = "Consulta a conta autenticada, com o perfil de acesso")
    @GetMapping("/me")
    public UsuarioResponse me() {
        return service.me();
    }
}