# Relatório de execução dos testes — Sprint 10

| | |
|---|---|
| **Responsável** | Pedro Lucas. A execução foi automatizada pelo Claude Code, a pedido dele, e conferida por ele; revisão de João Lucas R. Cabral (Analista de Qualidade) |
| **Data da execução** | 30/11/2026 |
| **Versão da aplicação** | `developer` em `42c50fc` (código congelado, preparado para a v1.0.0); a reexecução final inclui as correções dos defeitos D1 e D2 desta sprint |
| **Casos executados** | CT-01 a CT-11, CT-13 e CT-14. O CT-12 não foi executado (ver [seção 4](#4-ct-12-não-executado)) |
| **Roteiro de referência** | [Documento de Visão v1.7](../documento-de-visao.md), seção 6.2 |
| **Ambiente** | Local, com o mesmo código do publicado: PostgreSQL 16 com as migrations V1 a V13, a API empacotada (`cancha-backend-1.0.0.jar`) e o front-end de produção (`vite build` servido por `vite preview`). Banco recriado do zero antes de cada rodada |

A execução foi feita por integrante que não é o Product Owner, conforme a [issue #224](https://github.com/FGA0138-MDS-Ajax/2026.2-T03-Torvalds/issues/224).

## 1. Resumo

Cada caso foi executado em dois níveis, como no [relatório da Sprint 7](relatorio-sprint-7.md): **interface** (navegador seguindo os passos da seção 6.2, com um print por tela) e **API** (chamadas diretas aos endpoints, para os passos que pedem respostas HTTP e para as recusas que a tela não deixa tentar).

| Caso | Resultado |
|---|---|
| CT-01 Autenticação do usuário | **Passou** |
| CT-02 Acesso às disciplinas | **Passou** |
| CT-03 Localização de entrega e material | **Passou** |
| CT-04 Limite de navegação | **Passou** |
| CT-05 Agenda e próximas entregas | **Passou** |
| CT-06 Registro de anotação | **Falhou na 1ª execução** (defeito D1); **passou na reexecução**, com a correção |
| CT-07 Painel de progresso | **Passou** |
| CT-08 Integração front-end e API | **Passou** |
| CT-09 Regras e componentes isolados | **Passou** |
| CT-10 Fluxo completo do aluno | **Passou** |
| CT-11 Criação de conta, com escolha de perfil | **Passou** |
| CT-12 Criação de disciplina própria | **Não executado** — história fora do escopo |
| CT-13 Publicação de conteúdo pelo Representante Escolar | **Passou** (com a verificação complementar da [seção 3](#d2-avisos-de-recusa-do-representante-saem-genericos), que revelou o D2) |
| CT-14 Administração de contas e disciplinas | **Passou** |

| Nível | Verificações | Passaram | Falharam |
|---|---|---|---|
| Interface (reexecução) | 58 | 58 | 0 |
| API | 48 | 48 | 0 |
| Testes automatizados (CT-09) | 199 back-end + 324 front-end (com as correções) | todos | 0 |

Na primeira execução pela interface, uma verificação falhou: o passo 5 do CT-06 (defeito **D1**). Além dos passos do roteiro, os critérios de aceitação das histórias da sprint foram conferidos pela API, o que revelou o defeito **D2**, nos avisos de recusa da US11. Os dois foram registrados nas issues [#255](https://github.com/FGA0138-MDS-Ajax/2026.2-T03-Torvalds/issues/255) (D1) e [#256](https://github.com/FGA0138-MDS-Ajax/2026.2-T03-Torvalds/issues/256) (D2), corrigidos no [PR #258](https://github.com/FGA0138-MDS-Ajax/2026.2-T03-Torvalds/pull/258) e os casos reexecutados no mesmo dia, com banco limpo: 58 de 58 verificações pela interface e 48 de 48 pela API ([seção 3](#3-defeitos-encontrados)).

## 2. Execução por caso

### CT-01 — Autenticação do usuário

**Resultado: passou.**

| Passo | Resultado esperado | Observado |
|---|---|---|
| 2. Senha errada | "E-mail ou senha inválidos" e continua no login | A mensagem aparece e a tela continua em `/login`. API: `401` |
| 3. Senha correta | Abre o Início | Abre o Início. API: `200` com token |
| 4. Sair | Volta ao login | Volta ao login |
| 5. Início sem login | É levado ao login | Redireciona para `/login`. API sem token: `401` |

![Senha errada no login](../imagens/testes/sprint-10/ct01-senha-errada.png)

### CT-02 — Acesso às disciplinas

**Resultado: passou.** O Início mostra os 5 cards: Matemática, Português, História, Física e Química (carga renomeada na V13). O card de Química abre a página da disciplina (`/disciplinas/5`).

![Início com as cinco matérias](../imagens/testes/sprint-10/ct02-inicio-cards.png)

### CT-03 — Localização de entrega e material

**Resultado: passou.**

| Passo | Resultado esperado | Observado |
|---|---|---|
| 1. Abrir Química | Entregas por prazo, com título, tipo, prazo e situação; atrasadas em destaque | 7 entregas em ordem de prazo, com os quatro campos. Química não tem entrega atrasada na carga atual; o destaque foi conferido em História, onde "Proposta de pesquisa" (prazo 29/11) aparece no topo, marcada "Atrasada" |
| 2. Primeira entrega pendente | O prazo é o mesmo da Agenda | "Relatório de laboratório 1 corrigido", prazo 10/12, igual na Agenda e em `GET /disciplinas/5/atividades` |
| 3. Primeiro material | Abre em nova aba | "Química Nova na Escola" abre em nova aba (`target="_blank"`) |

![Página de Química](../imagens/testes/sprint-10/ct03-disciplina.png)

![Entrega atrasada em destaque, em História](../imagens/testes/sprint-10/ct03-atrasada-historia.png)

### CT-04 — Limite de navegação

**Resultado: passou.** Contagem a partir do Início, logo depois do login; conta cada clique em link, card ou botão.

| Alvo | Caminho | Computador | Celular (390 px) | Limite |
|---|---|---|---|---|
| Química | Card de Química no Início | 1 | 1 | 3 |
| Primeira entrega pendente de Química | A lista já aparece na página da disciplina | 1 | 1 | 3 |
| Primeiro material de Química | Card de Química → link do material | 2 | 2 | 3 |
| Química pelo menu | Matérias → Química | 2 | — | 3 |

Todos os alvos ficam abaixo do limite de 3 do REQ-02. A ressalva do relatório da Sprint 7 continua valendo: se uma tela de detalhe da entrega for criada, o caminho até ela chega a 3 cliques, sem folga.

![Química no celular](../imagens/testes/sprint-10/ct04-celular-quimica.png)

### CT-05 — Agenda e próximas entregas

**Resultado: passou.**

| Passo | Resultado esperado | Observado |
|---|---|---|
| 1. Próximas entregas no Início | As 5 não concluídas mais próximas, em ordem de prazo | 5 entregas em "Próximas tarefas", em ordem de prazo, nenhuma concluída |
| 2. Abrir a Agenda | Todas as entregas, cada uma na coluna da sua situação, em ordem de prazo | 25 cartões no Quadro (10 a fazer, 4 em andamento, 11 concluídas), o mesmo total de `GET /agenda`, cada coluna em ordem de prazo |
| 3. Desmarcar uma matéria em cada vista | A matéria some, em todas as vistas | Mês: Português, 2 → 1 item. Semana: Matemática, 8 → 7. Lista: Português, 2 → 1. Quadro: Português, 30 → 25 itens. Nenhum item da matéria desmarcada restou |
| 4. Só duas matérias marcadas | Só as entregas delas, na ordem por prazo | Química e Física: 12 cartões, só dessas duas matérias |
| 5. Mover um cartão com o filtro ativo | Muda de coluna, grava, mantém o filtro | "Lista 3: energia" foi para Em andamento; o filtro continuou; depois de recarregar a página, o cartão segue em Em andamento |
| 6. Limpar o filtro | Todas voltam | Os 25 cartões voltam |

![Quadro com duas matérias](../imagens/testes/sprint-10/ct05-quadro-duas-materias.png)

![Cartão movido com o filtro ativo](../imagens/testes/sprint-10/ct05-cartao-movido.png)

### CT-06 — Registro de anotação

**Resultado: falhou na primeira execução (D1); passou na reexecução.**

| Passo | Resultado esperado | Observado |
|---|---|---|
| 1. Criar "Resumo GQM" em Química | Aparece na lista, com a data | Aparece com data e hora. API: `201` |
| 2. Editar | O novo texto fica salvo | "Objetivo, questão e métrica" salvo. API: `200` |
| 3. Segunda anotação em Física | — | "Leis de Newton" criada. API: `201` |
| 4. Anotações dentro de Química | Só as de Química | Só "Resumo GQM" |
| 5. Tela com as anotações de todas as matérias | As duas, cada uma com a matéria | **1ª execução: falhou.** A tela Anotações mostrava uma matéria por vez, sem uma vista com todas juntas (D1). **Reexecução: passou.** "Todas as matérias" mostra "Leis de Newton — Física" e "Resumo GQM — Química" |
| 6. aluno2 abre Química | Não vê nada do aluno1 | Nenhuma anotação, nem na matéria nem na tela geral. API: listas vazias; editar a do aluno1 responde `404` |
| 7. Excluir a de Química | Pede confirmação, remove das duas vistas | Pede confirmação ("Excluir a anotação…? Isso não pode ser desfeito.") e a remove |

![Todas as matérias, depois da correção](../imagens/testes/sprint-10/ct06-tela-geral.png)

![Confirmação antes de excluir](../imagens/testes/sprint-10/ct06-confirmar-exclusao.png)

### CT-07 — Painel de progresso

**Resultado: passou.**

| Passo | Resultado esperado | Observado |
|---|---|---|
| 1. Progresso de Química | concluídas ÷ total × 100 | 3 concluídas de 7 |
| 2–3. Concluir uma entrega e ler de novo | (concluídas + 1) ÷ total, sem recarregar | 4 de 7 (57%), sem recarregar a página |
| 4. Progresso do semestre | concluídas ÷ entregas do semestre × 100 | 44% (11 de 25) → 48% (12 de 25). API `GET /progresso`: `{"concluidas": 12, "total": 25, "percentual": 48}` |

![Antes de concluir](../imagens/testes/sprint-10/ct07-antes.png)

![Depois de concluir, sem recarregar](../imagens/testes/sprint-10/ct07-depois.png)

### CT-08 — Integração front-end e API

**Resultado: passou.**

- Passo 1: ao abrir o Início, `GET /disciplinas` respondeu **200** com 5 itens, os mesmos 5 cards da tela.
- Passo 2: ao concluir uma entrega, `PATCH /atividades/14/status` respondeu **204** e a tela mudou sem recarregar.

> **Nota sobre o roteiro:** o CT-08 espera "200" na alteração, mas a API devolve **204 No Content**, que também é sucesso, só que sem corpo, como documentado no Swagger. Sugere-se trocar o texto do caso para "responde com sucesso (204)".

### CT-09 — Regras e componentes isolados

**Resultado: passou**, na mesma versão `42c50fc`.

- Back-end (`./mvnw test`): **198 testes, 0 falhas, 0 erros** na versão `42c50fc`; **199** com a correção do D2. "All coverage checks have been met" (JaCoCo): 96% das instruções e 87% dos ramos. Os casos de 0, 1 e 4 entregas concluídas de 4 estão em `PercentualConcluidoServiceTest` e `ProgressoServiceTest`.
- Front-end (`npx vitest run`): **34 arquivos e 319 testes** passando; com a correção do D1, **324**, com 89,76% das linhas cobertas (meta da Visão: 70%).
- CI do PR de integração ([#243](https://github.com/FGA0138-MDS-Ajax/2026.2-T03-Torvalds/pull/243)): verde.

### CT-10 — Fluxo completo do aluno

**Resultado: passou.** Login → Química (1 clique) → primeira entrega pendente, "Relatório de laboratório 1 corrigido", prazo 10/12, igual ao da lista → Concluir → Início. O progresso de Química subiu de 3/7 para 4/7, e o do semestre de 44% para 48%, pela regra do CT-07. Cada tela-alvo em até 2 cliques.

### CT-11 — Criação de conta, com escolha de perfil

**Resultado: passou.**

| Passo | Resultado esperado | Observado |
|---|---|---|
| 1. Aluno com matrícula | Conta criada, "Conta criada!" no Login | Criada; o Login mostra "Conta criada!". API: `201` |
| 2. Aluno sem matrícula | Idem; a matrícula em branco não impede | Criada. API: `201` |
| 3. Representante | O campo de matrícula some; a conta é criada; matrícula por fora da tela → 400 | O campo some ao escolher Representante; conta criada; com matrícula pela API: `400` |
| 4. E-mail já cadastrado | Não cria e avisa | "Este e-mail já está cadastrado." API: `409` |
| 5. Matrícula já usada | Não cria e avisa | "Esta matrícula UnB já está em uso." API: `409` |
| 6. Senha curta e confirmação diferente | A tela recusa; o back-end responde 400 na confirmação | "A senha precisa ter pelo menos 8 caracteres." e "As senhas não conferem."; API: `400` nos dois |
| 7. Perfil Administrador pela API | 400, nenhuma conta criada | `400` |
| 8. Entrar como o aluno novo | Matriculado nas 5 de exemplo, com 0% | As 5 matérias, progresso 0% (0 de 25) |
| 9. Entrar como o Representante novo | Não está nas de exemplo; vai às telas dele | Entra em `/representante`, sem turmas; `GET /disciplinas` como aluno: `403` |

![Perfil Representante sem o campo de matrícula](../imagens/testes/sprint-10/ct11-3-representante-sem-matricula.png)

![E-mail já cadastrado](../imagens/testes/sprint-10/ct11-4-email-duplicado.png)

![Aluno novo com as cinco matérias em 0%](../imagens/testes/sprint-10/ct11-8-aluno-novo-inicio.png)

### CT-13 — Publicação de conteúdo pelo Representante Escolar

**Resultado: passou.** Pré-condição montada pelo Administrador: "Bancos de Dados" designada ao rep1 e Química ao rep2.

| Passo | Resultado esperado | Observado |
|---|---|---|
| 1. Lista do Representante | Só as disciplinas designadas | Só as designadas a ele |
| 2. Publicar a atividade | Criada, com o autor registrado | "Lista de exercícios 1" publicada. API: `201`, `"minha": true` |
| 3. Publicar o material | Criado | "Slides da aula 1" publicado. API: `201` |
| 4. Editar a atividade e excluir o material | Edição salva; o material some | Título "(revisada)" e prazo 14/12 salvos; a exclusão pede confirmação ("Os alunos deixam de ver.") e o material some |
| 5. Matricular e tirar o aluno1 | Entra e sai da turma | "Aluno Teste 1" entra em "Alunos matriculados" e depois sai |
| 6. aluno1 abre a disciplina | Vê a atividade, sem ações de publicação | Vê "Lista de exercícios 1 (revisada)"; nenhum botão de publicar ou editar |
| 7. rep2 na disciplina do rep1, pela API | 403, conteúdo intacto | Abrir, publicar, editar e excluir: `403` nos quatro |
| 8. aluno1 tenta publicar, pela API | 403 | Publicar, editar, excluir e publicar material: `403` nos quatro |
| 9. Menu de cada perfil | Cada um só alcança as telas dele | Representante: só "Disciplinas"; Aluno: Início, Matérias, Anotações e Agenda. O Representante em `/agenda` volta a `/representante`; o aluno em `/representante` volta ao Início |

![Atividade e material publicados](../imagens/testes/sprint-10/ct13-2-3-publicados.png)

![Aluno vê a atividade publicada](../imagens/testes/sprint-10/ct13-6-aluno-ve-atividade.png)

### CT-14 — Administração de contas e disciplinas

**Resultado: passou.** O primeiro Administrador foi criado na subida da API, a partir de `CANCHA_ADMIN_EMAIL` e `CANCHA_ADMIN_SENHA`.

| Passo | Resultado esperado | Observado |
|---|---|---|
| 1. Tela de contas | Nome, e-mail, perfil e situação | Lista com os quatro dados de cada conta |
| 2. Alterar o perfil de um aluno para Representante | Vale no próximo acesso | "Bruno Teste agora é Representante escolar."; no login seguinte ele entra em `/representante`. Foi usada uma conta criada no CT-11, e não o aluno1, para não alterar a conta de teste usada nos outros casos |
| 3. Conceder Administrador | A conta alcança a administração | A conta promovida entra em `/admin`. API: `GET /admin/usuarios` → `200` |
| 4. Desativar o rep1 e tentar entrar | Login recusado | "Conta desativada. Procure o Administrador do cAnCHA." API: `403`; o token antigo passa a receber `401` |
| 5. Excluir a conta descartável | Pede confirmação; some da lista | "Excluir a conta de Descartavel (…)? Esta ação não pode ser desfeita." e a conta some. API: `204` |
| 6. Criar e editar a disciplina | Criada; nome e período salvos | "Banco de Dados · 2026.2" criada e editada para "Bancos de Dados · 2027.1" |
| 7. Designar um Representante | Ele passa a ver a disciplina | "Representantes de Bancos de Dados salvos."; a disciplina aparece na lista do Representante |
| 8. Aluno e Representante | Sem menu de administração; API 403 | O menu do aluno não tem administração, e `/admin` leva ao Início. API: listar, criar, desativar e excluir → `403` para Aluno e para Representante |

![Contas](../imagens/testes/sprint-10/ct14-1-contas.png)

![Login da conta desativada](../imagens/testes/sprint-10/ct14-4-login-desativada.png)

![Disciplina criada e Representante designado](../imagens/testes/sprint-10/ct14-6-7-disciplina-e-representante.png)

## 3. Defeitos encontrados

### D1 — A tela Anotações não reúne as anotações de todas as matérias

**Issue:** [#255](https://github.com/FGA0138-MDS-Ajax/2026.2-T03-Torvalds/issues/255). **Correção:** [PR #258](https://github.com/FGA0138-MDS-Ajax/2026.2-T03-Torvalds/pull/258).

**Caso:** CT-06, passo 5. **História:** US06a ([#86](https://github.com/FGA0138-MDS-Ajax/2026.2-T03-Torvalds/issues/86)) e US06b ([#250](https://github.com/FGA0138-MDS-Ajax/2026.2-T03-Torvalds/issues/250)).

A tela Anotações mostrava as matérias à esquerda e o caderno de **uma** matéria por vez. O passo 5 do CT-06 espera "a tela geral mostra as anotações das duas disciplinas, cada uma identificada pela matéria", o que a tela não fazia. O back-end já tinha o `GET /anotacoes`, com `disciplinaId` e `disciplinaNome`, mas o front-end não o usava.

**Classificação:** divergência entre o roteiro e a história. O critério 3 da US06a pede uma tela Anotações "que reúne as matérias do aluno", em que ele "escolhe a matéria, abre o caderno dela e busca", e isso a versão congelada já cumpria. Já o CT-06 (seção 6.2 da Visão) pede a vista com todas as anotações juntas. Por isso o D1 reprova o caso de teste, mas não um critério de aceitação.

**Correção:** opção **"Todas as matérias"** na lista da tela Anotações. Ela usa o `GET /anotacoes` e mostra cada anotação com a etiqueta da matéria, que abre o caderno dela. A busca também filtra pelo nome da matéria, e criar, editar e excluir continuam dentro da matéria. Com ela, a tela atende o critério 3 e o CT-06 ao mesmo tempo. Cinco testes novos em `AnotacoesPage.test.jsx`.

### D2 — Avisos de recusa do Representante saem genéricos

**Issue:** [#256](https://github.com/FGA0138-MDS-Ajax/2026.2-T03-Torvalds/issues/256). **Correção:** [PR #258](https://github.com/FGA0138-MDS-Ajax/2026.2-T03-Torvalds/pull/258).

**Verificação:** critérios 4 e 5 da US11 ([#248](https://github.com/FGA0138-MDS-Ajax/2026.2-T03-Torvalds/issues/248)), conferidos pela API além dos passos do CT-13. **Gravidade:** impede critério de aceitação.

| Critério da US11 | Esperado | Observado na `42c50fc` |
|---|---|---|
| 4. Editar ou excluir conteúdo de outra pessoa, inclusive da carga inicial | HTTP 403, "Você só pode alterar o que você mesmo publicou." | HTTP 403, "Acesso negado." |
| 5. Abrir ou publicar numa disciplina não designada | HTTP 403, "Você não é Representante desta turma." | HTTP 403, "Acesso negado." |

O serviço lançava as mensagens certas, mas o tratador global trocava toda recusa de acesso por "Acesso negado.". As telas não deixam o Representante tentar essas operações, porque os botões só aparecem no que é dele e nas turmas dele. O defeito aparece, portanto, para quem usa a API, e é nela que o critério verifica o aviso.

**Correção:** nova `AcessoNegadoException`, usada só nessas duas recusas de domínio. O tratador mostra a mensagem dela e mantém "Acesso negado." para as recusas do Spring Security, sem expor detalhes internos. Testes novos: `GlobalExceptionHandlerTest` (as duas situações) e `PublicacaoIntegracaoTest` (as mensagens dos critérios 4 e 5).

### Demais critérios conferidos pela API

| História | Critério | Observado |
|---|---|---|
| US06a | 2. Título obrigatório | `400` |
| US06a | 5. Anotar em disciplina sem matrícula | `403` |
| US11 | 6. Matricular quem já está na turma | `409`, "Aluno Teste 1 já está na turma." |
| US11 | 7. Administrador nas rotas do Representante | `403` |
| US12 | 7. Administrador muda o próprio perfil ou se desativa | `409`, "Você não pode alterar o perfil da própria conta." |
| US12 | 8. Disciplina repetida / período inválido | `409`, "Já existe uma disciplina com esse nome nesse período." / `400` |

**Reexecução:** com as duas correções, os casos foram executados de novo do início, com banco limpo: **58 de 58** verificações pela interface e **48 de 48** pela API.

## 4. CT-12 não executado

A US13b ([#156](https://github.com/FGA0138-MDS-Ajax/2026.2-T03-Torvalds/issues/156)) saiu do escopo por decisão do PO em 30/11, e o `POST /disciplinas` não existe. A criação de disciplinas ficou com o Administrador e foi verificada no CT-14, passo 6. O caso continua escrito na Visão para o caso de a história ser retomada.

## 5. Acessibilidade

Verificação automática com **axe-core 4.10.3** (regras WCAG 2.0 e 2.1, níveis A e AA) em 15 telas dos três perfis, no computador (1280×900) e no celular (390×844), num total de 30 auditorias. As telas: Login, Cadastro, Início, Matérias, Disciplina, Agenda, Anotações, Anotações › Todas as matérias, Configurações, Perfil, Página não encontrada, Representante, Disciplina do Representante, Contas e Disciplinas do Administrador.

**Resultado: 30 auditorias sem violações.**

Verificações manuais feitas na execução preliminar de 29/11 e mantidas nesta versão:
- `lang="pt-BR"` e título por tela.
- Ordem do Tab no Cadastro.
- Grupo "Perfil" com `fieldset` e `legend`.
- Botões de mostrar senha com `aria-pressed`.
- Foco visível.

**Limites:** o axe encontra cerca de um terço dos problemas de acessibilidade. O teste com leitor de tela (NVDA ou Orca), o zoom de 200% e o reflow a 320 px não foram feitos.

## 6. Situação para o aceite

| Item | Situação |
|---|---|
| Defeitos encontrados | 2: D1 (CT-06) e D2 (US11, critérios 4 e 5) |
| Correções | As duas integradas pelo [PR #258](https://github.com/FGA0138-MDS-Ajax/2026.2-T03-Torvalds/pull/258), com a CI aprovada |
| Histórias com todos os casos aprovados | US06a, US06b, US11, US12 e a escolha de perfil da US13a, considerando as correções |

**Pendente antes da Review final:**
- repetir no **ambiente publicado** o passo 5 do CT-06 e a recusa do CT-13;
- confirmar que o Render tem `CANCHA_ADMIN_EMAIL` e `CANCHA_ADMIN_SENHA`, pré-condição do CT-14;
- ajustar no CT-08 o texto "responde 200" para "responde com sucesso (204)".
