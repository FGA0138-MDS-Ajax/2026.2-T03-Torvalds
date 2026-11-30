package com.cancha.auth.security;

import static org.assertj.core.api.Assertions.assertThat;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import com.cancha.auth.model.Administrador;
import com.cancha.auth.model.Papel;
import com.cancha.auth.model.RepresentanteEscolar;
import com.cancha.auth.model.Usuario;
import com.cancha.auth.repository.UsuarioRepository;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.context.annotation.Import;
import org.springframework.http.MediaType;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.oauth2.jwt.JwtDecoder;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

/** Verifica a migration V12, o perfil no token e a autorização por perfil (#213). */
@SpringBootTest
@AutoConfigureMockMvc
@Transactional
@Import(PerfisEAutorizacaoIntegracaoTest.RotaRestritaDeTeste.class)
class PerfisEAutorizacaoIntegracaoTest {

  private static final String SENHA = "senha-de-teste-123";

  @Autowired private MockMvc mockMvc;
  @Autowired private UsuarioRepository usuarios;
  @Autowired private JwtService jwtService;
  @Autowired private JwtDecoder jwtDecoder;
  @Autowired private JdbcTemplate jdbc;

  private final BCryptPasswordEncoder encoder = new BCryptPasswordEncoder();

  /**
   * Rota usada só nos testes, para conferir o {@code @PreAuthorize} por perfil. Fica nas classes
   * de teste e por isso nunca entra na API publicada.
   */
  @RestController
  static class RotaRestritaDeTeste {
    @GetMapping("/teste-perfil/representante")
    @PreAuthorize("hasRole('REPRESENTANTE_ESCOLAR')")
    String soRepresentante() {
      return "ok";
    }
  }

  @Test
  void contasDaCargaDeExemploEstaoAtivasEConteudosNaoTemAutor() {
    assertThat(
            jdbc.queryForObject(
                "select count(*) from usuario where ativo = false", Integer.class))
        .isZero();
    assertThat(
            jdbc.queryForObject(
                "select count(*) from entrega where autor_id is not null", Integer.class))
        .isZero();
    assertThat(
            jdbc.queryForObject(
                "select count(*) from conteudo where autor_id is not null", Integer.class))
        .isZero();
  }

  @Test
  void loginDoAlunoEmiteTokenComPerfilAluno() throws Exception {
    String token = login("aluno1@cancha.test", "cancha-dev-123");

    assertThat(jwtDecoder.decode(token).getClaimAsString(JwtService.CLAIM_PAPEL))
        .isEqualTo("ALUNO");
  }

  @Test
  void representanteEntraEConsultaOProprioPerfilSemMatricula() throws Exception {
    salvar(new RepresentanteEscolar("Representante Teste", "rep@cancha.test", hash()));

    String token = login("rep@cancha.test", SENHA);

    assertThat(jwtDecoder.decode(token).getClaimAsString(JwtService.CLAIM_PAPEL))
        .isEqualTo("REPRESENTANTE_ESCOLAR");
    mockMvc
        .perform(get("/me").header("Authorization", "Bearer " + token))
        .andExpect(status().isOk())
        .andExpect(jsonPath("$.email").value("rep@cancha.test"))
        .andExpect(jsonPath("$.papel").value("REPRESENTANTE_ESCOLAR"))
        .andExpect(jsonPath("$.matriculaUnB").doesNotExist())
        .andExpect(jsonPath("$.senhaHash").doesNotExist());
  }

  @Test
  void meDoAlunoInformaOPerfilAluno() throws Exception {
    var aluno = usuarios.findByEmail("aluno1@cancha.test").orElseThrow();

    mockMvc
        .perform(get("/me").header("Authorization", "Bearer " + jwtService.emitir(aluno.getId())))
        .andExpect(status().isOk())
        .andExpect(jsonPath("$.papel").value("ALUNO"))
        .andExpect(jsonPath("$.matriculaUnB").value("260000001"));
  }

  @Test
  void rotasDeAdministracaoSaoSoDoAdministrador() throws Exception {
    var aluno = usuarios.findByEmail("aluno1@cancha.test").orElseThrow();
    var representante =
        salvar(new RepresentanteEscolar("Representante Teste", "rep2@cancha.test", hash()));
    var admin = salvar(new Administrador("Admin Teste", "admin@cancha.test", hash()));

    mockMvc.perform(get("/admin/qualquer")).andExpect(status().isUnauthorized());
    mockMvc
        .perform(get("/admin/qualquer").header("Authorization", bearer(aluno)))
        .andExpect(status().isForbidden());
    mockMvc
        .perform(get("/admin/qualquer").header("Authorization", bearer(representante)))
        .andExpect(status().isForbidden());
    // O Administrador passa pela autorização; esta rota específica não existe.
    mockMvc
        .perform(get("/admin/qualquer").header("Authorization", bearer(admin)))
        .andExpect(status().isNotFound());
  }

  @Test
  void preAuthorizeLiberaSoOPerfilExigido() throws Exception {
    var aluno = usuarios.findByEmail("aluno1@cancha.test").orElseThrow();
    var representante =
        salvar(new RepresentanteEscolar("Representante Teste", "rep3@cancha.test", hash()));

    mockMvc
        .perform(get("/teste-perfil/representante").header("Authorization", bearer(representante)))
        .andExpect(status().isOk());
    mockMvc
        .perform(get("/teste-perfil/representante").header("Authorization", bearer(aluno)))
        .andExpect(status().isForbidden());
  }

  @Test
  void contaQueNaoEhDeAlunoRecebe403NasRotasDoAlunoENao401() throws Exception {
    var representante =
        salvar(new RepresentanteEscolar("Representante Teste", "rep4@cancha.test", hash()));
    var admin = salvar(new Administrador("Admin Teste", "admin4@cancha.test", hash()));

    for (Usuario conta : java.util.List.of(representante, admin)) {
      for (String rota : java.util.List.of("/disciplinas", "/agenda", "/atividades/proximas")) {
        mockMvc
            .perform(get(rota).header("Authorization", bearer(conta)))
            .andExpect(status().isForbidden());
      }
      mockMvc
          .perform(get("/me").header("Authorization", bearer(conta)))
          .andExpect(status().isOk());
    }
  }

  private Usuario salvar(Usuario usuario) {
    return usuarios.saveAndFlush(usuario);
  }

  private String hash() {
    return encoder.encode(SENHA);
  }

  private String bearer(Usuario usuario) {
    Papel papel = usuario.getPapel();
    return "Bearer " + jwtService.emitir(usuario.getId(), papel);
  }

  private String login(String email, String senha) throws Exception {
    String corpo =
        mockMvc
            .perform(
                post("/auth/login")
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(
                        "{\"email\": \"" + email + "\", \"senha\": \"" + senha + "\"}"))
            .andExpect(status().isOk())
            .andReturn()
            .getResponse()
            .getContentAsString();
    var token = java.util.regex.Pattern.compile("\"token\"\\s*:\\s*\"([^\"]+)\"").matcher(corpo);
    assertThat(token.find()).as("resposta do login com token").isTrue();
    return token.group(1);
  }
}
