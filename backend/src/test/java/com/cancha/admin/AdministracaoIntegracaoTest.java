package com.cancha.admin;

import static org.assertj.core.api.Assertions.assertThat;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.delete;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.patch;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.put;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import com.cancha.auth.model.Administrador;
import com.cancha.auth.model.RepresentanteEscolar;
import com.cancha.auth.model.Usuario;
import com.cancha.auth.repository.UsuarioRepository;
import com.cancha.auth.security.JwtService;
import java.util.stream.Stream;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.MethodSource;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.http.MediaType;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.request.MockHttpServletRequestBuilder;
import org.springframework.transaction.annotation.Transactional;

/** Rotas do Administrador (US12, #223). */
@SpringBootTest
@AutoConfigureMockMvc
@Transactional
class AdministracaoIntegracaoTest {

  private static final String SENHA = "senha-de-teste-123";

  @Autowired private MockMvc mockMvc;
  @Autowired private UsuarioRepository usuarios;
  @Autowired private JwtService jwtService;
  @Autowired private JdbcTemplate jdbc;

  private final BCryptPasswordEncoder encoder = new BCryptPasswordEncoder();

  private Usuario admin;
  private Usuario representante;
  private Usuario aluno;

  @BeforeEach
  void prepararContas() {
    admin = usuarios.saveAndFlush(new Administrador("Admin Teste", "admin@cancha.test", hash()));
    representante =
        usuarios.saveAndFlush(
            new RepresentanteEscolar("Representante Teste", "rep@cancha.test", hash()));
    aluno = usuarios.findByEmail("aluno1@cancha.test").orElseThrow();
  }

  static Stream<MockHttpServletRequestBuilder> rotasDoAdministrador() {
    return Stream.of(
        get("/admin/usuarios"),
        patch("/admin/usuarios/1/papel").contentType(MediaType.APPLICATION_JSON).content(
            "{\"papel\": \"ADMINISTRADOR_SISTEMA\"}"),
        patch("/admin/usuarios/1/ativo").contentType(MediaType.APPLICATION_JSON).content(
            "{\"ativo\": false}"),
        delete("/admin/usuarios/1"),
        get("/admin/disciplinas"),
        post("/admin/disciplinas").contentType(MediaType.APPLICATION_JSON).content(
            "{\"nome\": \"Nova\", \"periodoLetivo\": \"2027.1\"}"),
        put("/admin/disciplinas/1").contentType(MediaType.APPLICATION_JSON).content(
            "{\"nome\": \"Nova\", \"periodoLetivo\": \"2027.1\"}"));
  }

  @ParameterizedTest
  @MethodSource("rotasDoAdministrador")
  void alunoERepresentanteRecebem403ESemTokenRecebe401(MockHttpServletRequestBuilder rota)
      throws Exception {
    mockMvc.perform(rota).andExpect(status().isUnauthorized());
    mockMvc.perform(rota.header("Authorization", bearer(aluno))).andExpect(status().isForbidden());
    mockMvc
        .perform(rota.header("Authorization", bearer(representante)))
        .andExpect(status().isForbidden());
    assertThat(jdbc.queryForObject("select count(*) from usuario where id = 1", Integer.class))
        .isEqualTo(1);
  }

  @Test
  void listaAsContasComPerfilESituacaoSemSenha() throws Exception {
    mockMvc
        .perform(get("/admin/usuarios").header("Authorization", bearer(admin)))
        .andExpect(status().isOk())
        .andExpect(jsonPath("$[?(@.email == 'aluno1@cancha.test')].papel").value("ALUNO"))
        .andExpect(
            jsonPath("$[?(@.email == 'aluno1@cancha.test')].matriculaUnB").value("260000001"))
        .andExpect(
            jsonPath("$[?(@.email == 'rep@cancha.test')].papel").value("REPRESENTANTE_ESCOLAR"))
        .andExpect(jsonPath("$[?(@.email == 'admin@cancha.test')].ativo").value(true))
        .andExpect(jsonPath("$[0].senhaHash").doesNotExist());
  }

  @Test
  void concedeOPerfilDeAdministradorQueValeNaHoraParaOTokenAntigo() throws Exception {
    String tokenAntigo = bearer(representante);

    mudarPapel(representante, "ADMINISTRADOR_SISTEMA")
        .andExpect(status().isOk())
        .andExpect(jsonPath("$.papel").value("ADMINISTRADOR_SISTEMA"));

    assertThat(papelNoBanco(representante)).isEqualTo("ADMINISTRADOR_SISTEMA");
    assertThat(linhas("representante_escolar", representante)).isZero();
    assertThat(linhas("administrador_sistema", representante)).isEqualTo(1);
    mockMvc
        .perform(get("/admin/usuarios").header("Authorization", tokenAntigo))
        .andExpect(status().isOk());
  }

  @Test
  void alunoQueViraRepresentantePerdeOsDadosDeAlunoEMantemOLogin() throws Exception {
    assertThat(matriculas(aluno)).isPositive();

    mudarPapel(aluno, "REPRESENTANTE_ESCOLAR")
        .andExpect(status().isOk())
        .andExpect(jsonPath("$.papel").value("REPRESENTANTE_ESCOLAR"))
        .andExpect(jsonPath("$.matriculaUnB").doesNotExist());

    assertThat(linhas("aluno", aluno)).isZero();
    assertThat(linhas("representante_escolar", aluno)).isEqualTo(1);
    assertThat(matriculas(aluno)).isZero();
    mockMvc
        .perform(
            post("/auth/login").contentType(MediaType.APPLICATION_JSON).content(
                "{\"email\": \"aluno1@cancha.test\", \"senha\": \"cancha-dev-123\"}"))
        .andExpect(status().isOk());
  }

  @Test
  void representanteQueViraAlunoComecaSemMatricula() throws Exception {
    mudarPapel(representante, "ALUNO")
        .andExpect(status().isOk())
        .andExpect(jsonPath("$.papel").value("ALUNO"))
        .andExpect(jsonPath("$.matriculaUnB").doesNotExist());

    assertThat(linhas("aluno", representante)).isEqualTo(1);
    assertThat(matriculas(representante)).isZero();
  }

  @Test
  void manterOMesmoPerfilNaoMudaNada() throws Exception {
    mudarPapel(aluno, "ALUNO")
        .andExpect(status().isOk())
        .andExpect(jsonPath("$.matriculaUnB").value("260000001"));
    assertThat(matriculas(aluno)).isPositive();
  }

  @Test
  void recusaPerfilInvalidoEContaInexistente() throws Exception {
    mockMvc
        .perform(
            patch("/admin/usuarios/" + aluno.getId() + "/papel")
                .header("Authorization", bearer(admin))
                .contentType(MediaType.APPLICATION_JSON)
                .content("{\"papel\": \"PROFESSOR\"}"))
        .andExpect(status().isBadRequest());
    mockMvc
        .perform(
            patch("/admin/usuarios/" + aluno.getId() + "/papel")
                .header("Authorization", bearer(admin))
                .contentType(MediaType.APPLICATION_JSON)
                .content("{}"))
        .andExpect(status().isBadRequest());
    mockMvc
        .perform(
            patch("/admin/usuarios/999999/ativo")
                .header("Authorization", bearer(admin))
                .contentType(MediaType.APPLICATION_JSON)
                .content("{\"ativo\": false}"))
        .andExpect(status().isNotFound());
    mockMvc
        .perform(delete("/admin/usuarios/999999").header("Authorization", bearer(admin)))
        .andExpect(status().isNotFound());
  }

  @Test
  void administradorNaoMexeNaPropriaConta() throws Exception {
    mudarPapel(admin, "ALUNO").andExpect(status().isConflict());
    mudarAtivo(admin, false).andExpect(status().isConflict());
    mockMvc
        .perform(delete("/admin/usuarios/" + admin.getId()).header("Authorization", bearer(admin)))
        .andExpect(status().isConflict());
    assertThat(papelNoBanco(admin)).isEqualTo("ADMINISTRADOR_SISTEMA");
  }

  @Test
  void contaDesativadaNaoEntraNemUsaOTokenAntigoAteSerReativada() throws Exception {
    String tokenAntigo = bearer(aluno);

    mudarAtivo(aluno, false).andExpect(status().isOk()).andExpect(jsonPath("$.ativo").value(false));

    login("aluno1@cancha.test", "cancha-dev-123")
        .andExpect(status().isForbidden())
        .andExpect(jsonPath("$.mensagem").value("Conta desativada. Procure o Administrador do cAnCHA."));
    // Senha errada continua com a resposta genérica: não revela que a conta existe.
    login("aluno1@cancha.test", "senha-errada-123").andExpect(status().isUnauthorized());
    mockMvc.perform(get("/me").header("Authorization", tokenAntigo))
        .andExpect(status().isUnauthorized());

    mudarAtivo(aluno, true).andExpect(status().isOk());
    login("aluno1@cancha.test", "cancha-dev-123").andExpect(status().isOk());
  }

  @Test
  void excluiAContaEMantemOConteudoPublicadoSemAutor() throws Exception {
    Long conteudoId = jdbc.queryForObject("select min(id) from conteudo", Long.class);
    jdbc.update("update conteudo set autor_id = ? where id = ?", representante.getId(), conteudoId);
    String tokenAntigo = bearer(representante);

    mockMvc
        .perform(
            delete("/admin/usuarios/" + representante.getId())
                .header("Authorization", bearer(admin)))
        .andExpect(status().isNoContent());

    assertThat(linhas("usuario", representante)).isZero();
    assertThat(
            jdbc.queryForObject(
                "select count(*) from conteudo where id = ? and autor_id is null",
                Integer.class,
                conteudoId))
        .isEqualTo(1);
    mockMvc.perform(get("/me").header("Authorization", tokenAntigo))
        .andExpect(status().isUnauthorized());
  }

  @Test
  void excluirAlunoApagaAsMatriculasDele() throws Exception {
    mockMvc
        .perform(delete("/admin/usuarios/" + aluno.getId()).header("Authorization", bearer(admin)))
        .andExpect(status().isNoContent());

    assertThat(linhas("usuario", aluno)).isZero();
    assertThat(matriculas(aluno)).isZero();
    login("aluno1@cancha.test", "cancha-dev-123").andExpect(status().isUnauthorized());
  }

  @Test
  void criaListaEEditaDisciplinas() throws Exception {
    String corpo =
        mockMvc
            .perform(
                post("/admin/disciplinas")
                    .header("Authorization", bearer(admin))
                    .contentType(MediaType.APPLICATION_JSON)
                    .content("{\"nome\": \"  Cálculo 1  \", \"periodoLetivo\": \"2027.1\"}"))
            .andExpect(status().isCreated())
            .andExpect(jsonPath("$.nome").value("Cálculo 1"))
            .andExpect(jsonPath("$.periodoLetivo").value("2027.1"))
            .andReturn()
            .getResponse()
            .getContentAsString();
    var id = java.util.regex.Pattern.compile("\"id\"\\s*:\\s*(\\d+)").matcher(corpo);
    assertThat(id.find()).isTrue();

    mockMvc
        .perform(get("/admin/disciplinas").header("Authorization", bearer(admin)))
        .andExpect(status().isOk())
        .andExpect(jsonPath("$[?(@.nome == 'Cálculo 1')].periodoLetivo").value("2027.1"));

    mockMvc
        .perform(
            put("/admin/disciplinas/" + id.group(1))
                .header("Authorization", bearer(admin))
                .contentType(MediaType.APPLICATION_JSON)
                .content("{\"nome\": \"Cálculo 2\", \"periodoLetivo\": \"2027.2\"}"))
        .andExpect(status().isOk())
        .andExpect(jsonPath("$.nome").value("Cálculo 2"))
        .andExpect(jsonPath("$.periodoLetivo").value("2027.2"));

    // Editar mantendo o mesmo nome e período não conta como repetição.
    mockMvc
        .perform(
            put("/admin/disciplinas/" + id.group(1))
                .header("Authorization", bearer(admin))
                .contentType(MediaType.APPLICATION_JSON)
                .content("{\"nome\": \"Cálculo 2\", \"periodoLetivo\": \"2027.2\"}"))
        .andExpect(status().isOk());
  }

  @Test
  void recusaDisciplinaRepetidaPeriodoInvalidoEDisciplinaInexistente() throws Exception {
    String repetida = "{\"nome\": \"Compiladores\", \"periodoLetivo\": \"2026.2\"}";
    mockMvc
        .perform(
            post("/admin/disciplinas")
                .header("Authorization", bearer(admin))
                .contentType(MediaType.APPLICATION_JSON)
                .content(repetida))
        .andExpect(status().isConflict());
    Long outra =
        jdbc.queryForObject(
            "select id from disciplina where nome = 'Teoria dos Números'", Long.class);
    mockMvc
        .perform(
            put("/admin/disciplinas/" + outra)
                .header("Authorization", bearer(admin))
                .contentType(MediaType.APPLICATION_JSON)
                .content(repetida))
        .andExpect(status().isConflict());
    mockMvc
        .perform(
            post("/admin/disciplinas")
                .header("Authorization", bearer(admin))
                .contentType(MediaType.APPLICATION_JSON)
                .content("{\"nome\": \"Nova\", \"periodoLetivo\": \"2027\"}"))
        .andExpect(status().isBadRequest());
    mockMvc
        .perform(
            post("/admin/disciplinas")
                .header("Authorization", bearer(admin))
                .contentType(MediaType.APPLICATION_JSON)
                .content("{\"nome\": \" \", \"periodoLetivo\": \"2027.1\"}"))
        .andExpect(status().isBadRequest());
    mockMvc
        .perform(
            put("/admin/disciplinas/999999")
                .header("Authorization", bearer(admin))
                .contentType(MediaType.APPLICATION_JSON)
                .content("{\"nome\": \"Nova\", \"periodoLetivo\": \"2027.1\"}"))
        .andExpect(status().isNotFound());
  }

  @Test
  void criarTurmaComecaSemRepresentantes() throws Exception {
    mockMvc
        .perform(
            post("/admin/disciplinas")
                .header("Authorization", bearer(admin))
                .contentType(MediaType.APPLICATION_JSON)
                .content("{\"nome\": \"Cálculo 1\", \"periodoLetivo\": \"2027.1\"}"))
        .andExpect(status().isCreated())
        .andExpect(jsonPath("$.representantes").isEmpty())
        .andExpect(jsonPath("$.codigoAcesso").doesNotExist());
  }

  @Test
  void escolheOsRepresentantesDaTurma() throws Exception {
    Long compiladores =
        jdbc.queryForObject("select id from disciplina where nome = 'Compiladores'", Long.class);

    definirRepresentantes(compiladores, "[" + representante.getId() + "]")
        .andExpect(status().isOk())
        .andExpect(jsonPath("$.representantes[0].email").value("rep@cancha.test"));
    mockMvc
        .perform(
            get("/representante/disciplinas").header("Authorization", bearer(representante)))
        .andExpect(jsonPath("$[0].nome").value("Compiladores"));

    definirRepresentantes(compiladores, "[" + aluno.getId() + "]")
        .andExpect(status().isBadRequest())
        .andExpect(jsonPath("$.mensagem").value("Aluno Teste 1 não é Representante Escolar."));
    definirRepresentantes(compiladores, "[999999]").andExpect(status().isNotFound());
    definirRepresentantes(999999L, "[]").andExpect(status().isNotFound());

    definirRepresentantes(compiladores, "[]")
        .andExpect(status().isOk())
        .andExpect(jsonPath("$.representantes").isEmpty());
  }

  @Test
  void representanteQueMudaDePerfilDeixaAsTurmas() throws Exception {
    Long compiladores =
        jdbc.queryForObject("select id from disciplina where nome = 'Compiladores'", Long.class);
    definirRepresentantes(compiladores, "[" + representante.getId() + "]");

    mudarPapel(representante, "ALUNO").andExpect(status().isOk());

    assertThat(
            jdbc.queryForObject(
                "select count(*) from disciplina_representante where representante_id = ?",
                Integer.class,
                representante.getId()))
        .isZero();
  }

  private org.springframework.test.web.servlet.ResultActions definirRepresentantes(
      Long disciplinaId, String ids) throws Exception {
    return mockMvc.perform(
        put("/admin/disciplinas/" + disciplinaId + "/representantes")
            .header("Authorization", bearer(admin))
            .contentType(MediaType.APPLICATION_JSON)
            .content("{\"representanteIds\": " + ids + "}"));
  }

  private org.springframework.test.web.servlet.ResultActions mudarPapel(Usuario conta, String papel)
      throws Exception {
    return mockMvc.perform(
        patch("/admin/usuarios/" + conta.getId() + "/papel")
            .header("Authorization", bearer(admin))
            .contentType(MediaType.APPLICATION_JSON)
            .content("{\"papel\": \"" + papel + "\"}"));
  }

  private org.springframework.test.web.servlet.ResultActions mudarAtivo(Usuario conta, boolean ativo)
      throws Exception {
    return mockMvc.perform(
        patch("/admin/usuarios/" + conta.getId() + "/ativo")
            .header("Authorization", bearer(admin))
            .contentType(MediaType.APPLICATION_JSON)
            .content("{\"ativo\": " + ativo + "}"));
  }

  private org.springframework.test.web.servlet.ResultActions login(String email, String senha)
      throws Exception {
    return mockMvc.perform(
        post("/auth/login")
            .contentType(MediaType.APPLICATION_JSON)
            .content("{\"email\": \"" + email + "\", \"senha\": \"" + senha + "\"}"));
  }

  private String papelNoBanco(Usuario conta) {
    return jdbc.queryForObject(
        "select papel from usuario where id = ?", String.class, conta.getId());
  }

  private int linhas(String tabela, Usuario conta) {
    return jdbc.queryForObject(
        "select count(*) from " + tabela + " where id = ?", Integer.class, conta.getId());
  }

  private int matriculas(Usuario conta) {
    return jdbc.queryForObject(
        "select count(*) from matricula where aluno_id = ?", Integer.class, conta.getId());
  }

  private String hash() {
    return encoder.encode(SENHA);
  }

  private String bearer(Usuario conta) {
    return "Bearer " + jwtService.emitir(conta.getId(), conta.getPapel());
  }
}
