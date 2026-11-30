package com.cancha.publicacao;

import static org.assertj.core.api.Assertions.assertThat;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.delete;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.put;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import com.cancha.auth.model.Administrador;
import com.cancha.auth.model.RepresentanteEscolar;
import com.cancha.auth.model.Usuario;
import com.cancha.auth.repository.UsuarioRepository;
import com.cancha.auth.security.JwtService;
import java.util.regex.Pattern;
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
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.ResultActions;
import org.springframework.test.web.servlet.request.MockHttpServletRequestBuilder;
import org.springframework.transaction.annotation.Transactional;

/** Publicação de atividades e materiais pelo Representante Escolar (US11, #214). */
@SpringBootTest
@AutoConfigureMockMvc
@Transactional
class PublicacaoIntegracaoTest {

  private static final String ATIVIDADE =
      "{\"titulo\": \"Lista 4\", \"descricao\": \"Exercícios 1 a 10\","
          + " \"tipo\": \"Lista\", \"prazo\": \"2099-12-10T23:59:00\"}";
  private static final String MATERIAL =
      "{\"titulo\": \"Slides da aula 5\", \"tipo\": \"Slides\","
          + " \"urlOuArquivo\": \"https://exemplo.com/aula5.pdf\"}";

  @Autowired private MockMvc mockMvc;
  @Autowired private UsuarioRepository usuarios;
  @Autowired private JwtService jwtService;
  @Autowired private JdbcTemplate jdbc;
  @Autowired private jakarta.persistence.EntityManager entityManager;

  private Usuario representante;
  private Usuario outroRepresentante;
  private Usuario aluno;
  private Usuario admin;
  private Long compiladores;

  @BeforeEach
  void preparar() {
    representante =
        usuarios.saveAndFlush(new RepresentanteEscolar("Rep Um", "rep1@cancha.test", "hash"));
    outroRepresentante =
        usuarios.saveAndFlush(new RepresentanteEscolar("Rep Dois", "rep2@cancha.test", "hash"));
    admin = usuarios.saveAndFlush(new Administrador("Admin", "admin@cancha.test", "hash"));
    aluno = usuarios.findByEmail("aluno1@cancha.test").orElseThrow();
    compiladores =
        jdbc.queryForObject("select id from disciplina where nome = 'Matemática'", Long.class);
    // O Administrador deu Matemática aos dois Representantes.
    for (Usuario rep : new Usuario[] {representante, outroRepresentante}) {
      jdbc.update(
          "insert into disciplina_representante (disciplina_id, representante_id) values (?, ?)",
          compiladores,
          rep.getId());
    }
  }

  static Stream<String> rotasDeEscrita() {
    return Stream.of(
        "POST /disciplinas/{d}/atividades",
        "PUT /atividades/1",
        "DELETE /atividades/1",
        "POST /disciplinas/{d}/conteudos",
        "PUT /conteudos/1",
        "DELETE /conteudos/1",
        "GET /representante/disciplinas",
        "GET /representante/disciplinas/{d}",
        "GET /representante/disciplinas/{d}/alunos",
        "DELETE /representante/disciplinas/{d}/alunos/1",
        "POST /representante/disciplinas/{d}/alunos",
        "GET /representante/alunos");
  }

  @ParameterizedTest
  @MethodSource("rotasDeEscrita")
  void alunoEAdministradorRecebem403(String rota) throws Exception {
    for (Usuario conta : new Usuario[] {aluno, admin}) {
      mockMvc
          .perform(pedido(rota).header("Authorization", bearer(conta)))
          .andExpect(status().isForbidden());
    }
  }

  @Test
  void representantePublicaAtividadeQueOAlunoMatriculadoVe() throws Exception {
    publicar("atividades", ATIVIDADE, representante)
        .andExpect(status().isCreated())
        .andExpect(jsonPath("$.titulo").value("Lista 4"))
        .andExpect(jsonPath("$.minha").value(true));

    assertThat(
            jdbc.queryForObject(
                "select autor_id from entrega where titulo = 'Lista 4'", Long.class))
        .isEqualTo(representante.getId());
    mockMvc
        .perform(
            get("/disciplinas/" + compiladores + "/atividades")
                .header("Authorization", bearer(aluno)))
        .andExpect(status().isOk())
        .andExpect(jsonPath("$[?(@.titulo == 'Lista 4')]").isNotEmpty());
  }

  @Test
  void representantePublicaMaterialQueOAlunoMatriculadoVe() throws Exception {
    publicar("conteudos", MATERIAL, representante)
        .andExpect(status().isCreated())
        .andExpect(jsonPath("$.titulo").value("Slides da aula 5"))
        .andExpect(jsonPath("$.dataPublicacao").isNotEmpty())
        .andExpect(jsonPath("$.minha").value(true));

    mockMvc
        .perform(
            get("/disciplinas/" + compiladores + "/conteudos")
                .header("Authorization", bearer(aluno)))
        .andExpect(status().isOk())
        .andExpect(jsonPath("$[?(@.titulo == 'Slides da aula 5')].urlOuArquivo")
            .value("https://exemplo.com/aula5.pdf"));
  }

  @Test
  void representanteEditaEExcluiAProprioAtividade() throws Exception {
    long id = idDe(publicar("atividades", ATIVIDADE, representante));

    mockMvc
        .perform(
            put("/atividades/" + id)
                .header("Authorization", bearer(representante))
                .contentType(MediaType.APPLICATION_JSON)
                .content(
                    "{\"titulo\": \"Lista 4 corrigida\", \"descricao\": \" \","
                        + " \"tipo\": \"Lista\", \"prazo\": \"2099-12-11T10:00:00\"}"))
        .andExpect(status().isOk())
        .andExpect(jsonPath("$.titulo").value("Lista 4 corrigida"))
        .andExpect(jsonPath("$.descricao").doesNotExist())
        .andExpect(jsonPath("$.prazo").value("2099-12-11T10:00:00"));

    mockMvc
        .perform(delete("/atividades/" + id).header("Authorization", bearer(representante)))
        .andExpect(status().isNoContent());
    assertThat(jdbc.queryForObject("select count(*) from entrega where id = ?", Integer.class, id))
        .isZero();
  }

  @Test
  void representanteEditaEExcluiOProprioMaterial() throws Exception {
    long id = idDe(publicar("conteudos", MATERIAL, representante));

    mockMvc
        .perform(
            put("/conteudos/" + id)
                .header("Authorization", bearer(representante))
                .contentType(MediaType.APPLICATION_JSON)
                .content(
                    "{\"titulo\": \"Slides novos\", \"tipo\": \"Slides\","
                        + " \"urlOuArquivo\": \"https://exemplo.com/novos.pdf\"}"))
        .andExpect(status().isOk())
        .andExpect(jsonPath("$.titulo").value("Slides novos"))
        .andExpect(jsonPath("$.urlOuArquivo").value("https://exemplo.com/novos.pdf"));

    mockMvc
        .perform(delete("/conteudos/" + id).header("Authorization", bearer(representante)))
        .andExpect(status().isNoContent());
    assertThat(
            jdbc.queryForObject("select count(*) from conteudo where id = ?", Integer.class, id))
        .isZero();
  }

  @Test
  void representanteNaoMexeNoQueOutroPublicou() throws Exception {
    long atividade = idDe(publicar("atividades", ATIVIDADE, outroRepresentante));
    long material = idDe(publicar("conteudos", MATERIAL, outroRepresentante));

    mockMvc
        .perform(
            put("/atividades/" + atividade)
                .header("Authorization", bearer(representante))
                .contentType(MediaType.APPLICATION_JSON)
                .content(ATIVIDADE))
        .andExpect(status().isForbidden());
    mockMvc
        .perform(delete("/atividades/" + atividade).header("Authorization", bearer(representante)))
        .andExpect(status().isForbidden());
    mockMvc
        .perform(
            put("/conteudos/" + material)
                .header("Authorization", bearer(representante))
                .contentType(MediaType.APPLICATION_JSON)
                .content(MATERIAL))
        .andExpect(status().isForbidden());
    mockMvc
        .perform(delete("/conteudos/" + material).header("Authorization", bearer(representante)))
        .andExpect(status().isForbidden())
        .andExpect(
            jsonPath("$.mensagem").value("Você só pode alterar o que você mesmo publicou."));
  }

  @Test
  void representanteNaoMexeNaCargaDeExemplo() throws Exception {
    Long semAutor = jdbc.queryForObject("select min(id) from entrega", Long.class);
    Long materialSemAutor = jdbc.queryForObject("select min(id) from conteudo", Long.class);

    mockMvc
        .perform(delete("/atividades/" + semAutor).header("Authorization", bearer(representante)))
        .andExpect(status().isForbidden())
        .andExpect(
            jsonPath("$.mensagem").value("Você só pode alterar o que você mesmo publicou."));
    mockMvc
        .perform(
            delete("/conteudos/" + materialSemAutor)
                .header("Authorization", bearer(representante)))
        .andExpect(status().isForbidden());
  }

  @Test
  void soMexeNasTurmasQueOAdministradorLheDeu() throws Exception {
    Long teoria =
        jdbc.queryForObject(
            "select id from disciplina where nome = 'Física'", Long.class);

    mockMvc
        .perform(
            post("/disciplinas/" + teoria + "/atividades")
                .header("Authorization", bearer(representante))
                .contentType(MediaType.APPLICATION_JSON)
                .content(ATIVIDADE))
        .andExpect(status().isForbidden())
        .andExpect(jsonPath("$.mensagem").value("Você não é Representante desta turma."));
    for (String rota :
        new String[] {
          "/representante/disciplinas/" + teoria, "/representante/disciplinas/" + teoria + "/alunos"
        }) {
      mockMvc
          .perform(get(rota).header("Authorization", bearer(representante)))
          .andExpect(status().isForbidden());
    }
    mockMvc
        .perform(
            post("/disciplinas/999999/conteudos")
                .header("Authorization", bearer(representante))
                .contentType(MediaType.APPLICATION_JSON)
                .content(MATERIAL))
        .andExpect(status().isNotFound());
    mockMvc
        .perform(delete("/atividades/999999").header("Authorization", bearer(representante)))
        .andExpect(status().isNotFound());
    mockMvc
        .perform(delete("/conteudos/999999").header("Authorization", bearer(representante)))
        .andExpect(status().isNotFound());
  }

  @Test
  void quemDeixaDeCuidarDaTurmaNaoEditaMaisOQuePublicou() throws Exception {
    long id = idDe(publicar("atividades", ATIVIDADE, representante));
    jdbc.update(
        "delete from disciplina_representante where representante_id = ?", representante.getId());
    // Cada requisição real tem a sua transação; aqui o teste inteiro é uma só.
    entityManager.clear();

    mockMvc
        .perform(delete("/atividades/" + id).header("Authorization", bearer(representante)))
        .andExpect(status().isForbidden());
  }

  @Test
  void representanteVeOsAlunosETiraUmDaTurma() throws Exception {
    long atividade = idDe(publicar("atividades", ATIVIDADE, representante));
    jdbc.update(
        "insert into progresso_atividade (aluno_id, entrega_id, status) values (?, ?, 'CONCLUIDA')",
        aluno.getId(),
        atividade);

    mockMvc
        .perform(
            get("/representante/disciplinas/" + compiladores + "/alunos")
                .header("Authorization", bearer(representante)))
        .andExpect(status().isOk())
        .andExpect(jsonPath("$[?(@.email == 'aluno1@cancha.test')].matriculaUnB").value("260000001"))
        .andExpect(jsonPath("$[0].senhaHash").doesNotExist());

    mockMvc
        .perform(
            delete("/representante/disciplinas/" + compiladores + "/alunos/" + aluno.getId())
                .header("Authorization", bearer(representante)))
        .andExpect(status().isNoContent());

    assertThat(
            jdbc.queryForObject(
                "select count(*) from matricula where aluno_id = ? and disciplina_id = ?",
                Integer.class,
                aluno.getId(),
                compiladores))
        .isZero();
    assertThat(
            jdbc.queryForObject(
                "select count(*) from progresso_atividade where aluno_id = ? and entrega_id = ?",
                Integer.class,
                aluno.getId(),
                atividade))
        .isZero();
    mockMvc
        .perform(
            get("/disciplinas/" + compiladores + "/conteudos")
                .header("Authorization", bearer(aluno)))
        .andExpect(status().isForbidden());
    mockMvc
        .perform(
            delete("/representante/disciplinas/" + compiladores + "/alunos/" + aluno.getId())
                .header("Authorization", bearer(representante)))
        .andExpect(status().isNotFound());
  }

  @Test
  void representanteMatriculaUmAlunoCadastradoQuePassaAVerATurma() throws Exception {
    Long teoria =
        jdbc.queryForObject(
            "select id from disciplina where nome = 'Física'", Long.class);
    jdbc.update(
        "insert into disciplina_representante (disciplina_id, representante_id) values (?, ?)",
        teoria,
        representante.getId());
    jdbc.update("delete from matricula where disciplina_id = ? and aluno_id = ?", teoria, aluno.getId());
    entityManager.clear();

    mockMvc
        .perform(get("/representante/alunos").header("Authorization", bearer(representante)))
        .andExpect(status().isOk())
        .andExpect(jsonPath("$[?(@.email == 'aluno1@cancha.test')].matriculaUnB").value("260000001"))
        .andExpect(jsonPath("$[?(@.email == 'rep1@cancha.test')]").isEmpty())
        .andExpect(jsonPath("$[0].senhaHash").doesNotExist());

    matricular(teoria, aluno.getId())
        .andExpect(status().isCreated())
        .andExpect(jsonPath("$.email").value("aluno1@cancha.test"));
    mockMvc
        .perform(get("/disciplinas").header("Authorization", bearer(aluno)))
        .andExpect(jsonPath("$[?(@.nome == 'Física')]").isNotEmpty());

    matricular(teoria, aluno.getId())
        .andExpect(status().isConflict())
        .andExpect(jsonPath("$.mensagem").value("Aluno Teste 1 já está na turma."));
  }

  @Test
  void naoMatriculaQuemNaoEAlunoAtivoNemEmTurmaDeOutro() throws Exception {
    matricular(compiladores, representante.getId()).andExpect(status().isNotFound());
    matricular(compiladores, 999999L).andExpect(status().isNotFound());

    jdbc.update("update usuario set ativo = false where id = ?", aluno.getId());
    entityManager.clear();
    mockMvc
        .perform(get("/representante/alunos").header("Authorization", bearer(representante)))
        .andExpect(jsonPath("$[?(@.email == 'aluno1@cancha.test')]").isEmpty());

    Long teoria =
        jdbc.queryForObject(
            "select id from disciplina where nome = 'Física'", Long.class);
    Long aluno2 = usuarios.findByEmail("aluno2@cancha.test").orElseThrow().getId();
    matricular(teoria, aluno2).andExpect(status().isForbidden());
    mockMvc
        .perform(
            post("/representante/disciplinas/" + compiladores + "/alunos")
                .header("Authorization", bearer(representante))
                .contentType(MediaType.APPLICATION_JSON)
                .content("{}"))
        .andExpect(status().isBadRequest());
  }

  private ResultActions matricular(Long disciplinaId, Long alunoId) throws Exception {
    return mockMvc.perform(
        post("/representante/disciplinas/" + disciplinaId + "/alunos")
            .header("Authorization", bearer(representante))
            .contentType(MediaType.APPLICATION_JSON)
            .content("{\"alunoId\": " + alunoId + "}"));
  }

  @Test
  void recusaDadosInvalidos() throws Exception {
    publicar(
            "atividades",
            "{\"titulo\": \" \", \"tipo\": \"Lista\", \"prazo\": \"2099-12-10T23:59:00\"}",
            representante)
        .andExpect(status().isBadRequest());
    publicar("atividades", "{\"titulo\": \"Lista\", \"tipo\": \"Lista\"}", representante)
        .andExpect(status().isBadRequest());
    publicar(
            "conteudos",
            "{\"titulo\": \"Ruim\", \"tipo\": \"Link\", \"urlOuArquivo\": \"javascript:alert(1)\"}",
            representante)
        .andExpect(status().isBadRequest());
  }

  @Test
  void listaSoAsTurmasDoRepresentanteEMarcaOQueEDele() throws Exception {
    publicar("atividades", ATIVIDADE, representante);
    publicar("conteudos", MATERIAL, outroRepresentante);

    mockMvc
        .perform(get("/representante/disciplinas").header("Authorization", bearer(representante)))
        .andExpect(status().isOk())
        .andExpect(jsonPath("$.length()").value(1))
        .andExpect(jsonPath("$[0].nome").value("Matemática"));
    mockMvc
        .perform(
            get("/representante/disciplinas/" + compiladores)
                .header("Authorization", bearer(representante)))
        .andExpect(status().isOk())
        .andExpect(jsonPath("$.nome").value("Matemática"))
        .andExpect(jsonPath("$.atividades[?(@.titulo == 'Lista 4')].minha").value(true))
        .andExpect(jsonPath("$.materiais[?(@.titulo == 'Slides da aula 5')].minha").value(false))
        .andExpect(jsonPath("$.materiais[?(@.titulo == 'GeoGebra')].minha").value(false));
  }

  private MockHttpServletRequestBuilder pedido(String rota) {
    String[] partes = rota.replace("{d}", String.valueOf(compiladores)).split(" ");
    String corpo =
        partes[1].endsWith("/alunos")
            ? "{\"alunoId\": 1}"
            : partes[1].contains("conteudos") ? MATERIAL : ATIVIDADE;
    return switch (partes[0]) {
      case "POST" -> post(partes[1]).contentType(MediaType.APPLICATION_JSON).content(corpo);
      case "PUT" -> put(partes[1]).contentType(MediaType.APPLICATION_JSON).content(corpo);
      case "DELETE" -> delete(partes[1]);
      default -> get(partes[1]);
    };
  }

  private ResultActions publicar(String tipo, String corpo, Usuario conta) throws Exception {
    return mockMvc.perform(
        post("/disciplinas/" + compiladores + "/" + tipo)
            .header("Authorization", bearer(conta))
            .contentType(MediaType.APPLICATION_JSON)
            .content(corpo));
  }

  private static long idDe(ResultActions resposta) throws Exception {
    var id =
        Pattern.compile("\"id\"\\s*:\\s*(\\d+)")
            .matcher(resposta.andReturn().getResponse().getContentAsString());
    assertThat(id.find()).isTrue();
    return Long.parseLong(id.group(1));
  }

  private String bearer(Usuario conta) {
    return "Bearer " + jwtService.emitir(conta.getId(), conta.getPapel());
  }
}
