package com.cancha.auth.service;

import com.cancha.auth.dto.CadastroRequest;
import com.cancha.auth.dto.LoginRequest;
import com.cancha.auth.dto.LoginResponse;
import com.cancha.auth.dto.UsuarioResponse;
import com.cancha.auth.exception.CadastroDuplicadoException;
import com.cancha.auth.model.Aluno;
import com.cancha.auth.model.Papel;
import com.cancha.auth.model.RepresentanteEscolar;
import com.cancha.auth.repository.AlunoRepository;
import com.cancha.auth.repository.UsuarioRepository;
import com.cancha.auth.security.JwtService;
import com.cancha.discipline.model.Matricula;
import com.cancha.discipline.repository.DisciplinaRepository;
import com.cancha.discipline.repository.MatriculaRepository;
import java.sql.SQLException;
import java.util.List;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.security.authentication.AuthenticationCredentialsNotFoundException;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.DisabledException;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/** Gerencia cadastro, autenticação e consulta do perfil da conta autenticada. */
@Service
@Transactional(readOnly = true)
public class AuthService {

    private static final List<String> DISCIPLINAS_EXEMPLO =
            List.of(
                    "Compiladores",
                    "Gestão e Produção da Qualidade",
                    "Projeto Integrador em Engenharia",
                    "Teoria dos Números",
                    "Métodos de Desenvolvimento de Software");

    private final AlunoRepository alunos;
    private final UsuarioRepository usuarios;
    private final DisciplinaRepository disciplinas;
    private final MatriculaRepository matriculas;
    private final JwtService jwtService;
    private final UsuarioAutenticado usuarioAutenticado;
    private final BCryptPasswordEncoder passwordEncoder = new BCryptPasswordEncoder();
    private final String hashSimulado;

    public AuthService(
            AlunoRepository alunos,
            UsuarioRepository usuarios,
            DisciplinaRepository disciplinas,
            MatriculaRepository matriculas,
            JwtService jwtService,
            UsuarioAutenticado usuarioAutenticado) {
        this.alunos = alunos;
        this.usuarios = usuarios;
        this.disciplinas = disciplinas;
        this.matriculas = matriculas;
        this.jwtService = jwtService;
        this.usuarioAutenticado = usuarioAutenticado;
        this.hashSimulado = passwordEncoder.encode("comparacao-interna-sem-conta");
    }

    @Transactional
    public UsuarioResponse cadastrar(CadastroRequest request) {
        Papel papel = request.papelEscolhido();
        if (papel == Papel.ADMINISTRADOR_SISTEMA) {
            // Também barrado na validação do pedido; aqui protege outras chamadas ao serviço.
            throw new IllegalArgumentException(
                    "O perfil Administrador não pode ser escolhido no cadastro.");
        }

        String matriculaUnB = request.matriculaUnB();
        if (matriculaUnB != null && matriculaUnB.isEmpty()) {
            matriculaUnB = null;
        }

        if (usuarios.existsByEmail(request.email())) {
            throw new CadastroDuplicadoException("E-mail já cadastrado.");
        }
        String senhaHash = passwordEncoder.encode(request.senha());

        if (papel == Papel.REPRESENTANTE_ESCOLAR) {
            // O Representante publica conteúdo; não é matriculado nas disciplinas de exemplo.
            try {
                return UsuarioResponse.de(
                        usuarios.saveAndFlush(
                                new RepresentanteEscolar(
                                        request.nome(), request.email(), senhaHash)));
            } catch (DataIntegrityViolationException ex) {
                if (isViolacaoDeUnicidade(ex)) {
                    throw new CadastroDuplicadoException("E-mail já cadastrado.");
                }
                throw ex;
            }
        }

        if (matriculaUnB != null && alunos.existsByMatriculaUnB(matriculaUnB)) {
            throw new CadastroDuplicadoException("Matrícula UnB já cadastrada.");
        }

        var disciplinasExemplo = disciplinas.findByNomeIn(DISCIPLINAS_EXEMPLO);
        if (disciplinasExemplo.size() != DISCIPLINAS_EXEMPLO.size()) {
            throw new IllegalStateException(
                    "As cinco disciplinas de exemplo necessárias ao cadastro não estão disponíveis.");
        }

        var aluno = new Aluno(request.nome(), request.email(), senhaHash, matriculaUnB);
        try {
            var alunoSalvo = alunos.saveAndFlush(aluno);
            matriculas.saveAll(
                    disciplinasExemplo.stream()
                            .map(disciplina -> new Matricula(alunoSalvo, disciplina))
                            .toList());
            return UsuarioResponse.de(alunoSalvo);
        } catch (DataIntegrityViolationException ex) {
            if (isViolacaoDeUnicidade(ex)) {
                throw new CadastroDuplicadoException(
                        "E-mail ou matrícula UnB já cadastrados.");
            }
            throw ex;
        }
    }

    public LoginResponse login(LoginRequest request) {
        var usuario = usuarios.findByEmail(request.email());

        // Executa BCrypt mesmo sem encontrar o e-mail, reduzindo diferenças de tempo
        String hash = usuario.map(u -> u.getSenhaHash()).orElse(hashSimulado);
        boolean senhaCorreta = passwordEncoder.matches(request.senha(), hash);

        if (usuario.isEmpty() || !senhaCorreta) {
            throw new BadCredentialsException("E-mail ou senha inválidos");
        }

        var conta = usuario.orElseThrow();
        if (!conta.isAtivo()) {
            throw new DisabledException(
                    "Conta desativada. Procure o Administrador do cAnCHA.");
        }
        return new LoginResponse(jwtService.emitir(conta.getId(), conta.getPapel()));
    }

    public UsuarioResponse me() {
        var usuario =
                usuarios
                        .findById(usuarioAutenticado.id())
                        .orElseThrow(
                                () ->
                                        new AuthenticationCredentialsNotFoundException(
                                                "Usuário autenticado não encontrado."));

        return UsuarioResponse.de(usuario);
    }

    private boolean isViolacaoDeUnicidade(Throwable ex) {
        for (Throwable causa = ex; causa != null; causa = causa.getCause()) {
            if (causa instanceof SQLException sqlException
                    && "23505".equals(sqlException.getSQLState())) {
                return true;
            }
        }
        return false;
    }
}