# Roteiro da apresentação final

| | |
|---|---|
| **Evento** | Apresentação final do cAnCHA ao professor |
| **Data** | 30/11/2026 |
| **Ambiente** | [Frontend publicado](https://cancha-frontend-ew8b.onrender.com) (Render), com o [backend](https://cancha-backend-07nv.onrender.com) e o banco no Neon |
| **Branch publicada** | `developer` |
| **Casos demonstrados** | CT-01, CT-02, CT-03, CT-04, CT-05, CT-06, CT-07, CT-08, CT-09 e CT-10 |
| **Roteiro de referência** | [Documento de Visão](../documento-de-visao.md), seção 6.2 |
| **Duração prevista** | 12 a 15 minutos de demonstração |

Este roteiro organiza a demonstração do sistema em uma sequência única, pensada para que cada tela aberta sirva de evidência de um caso de teste da seção 6.2 do Documento de Visão. A ordem não é a numérica: ela segue o caminho natural de uso do produto, para que a navegação não precise voltar atrás.

Qualquer integrante do grupo pode conduzir a apresentação a partir deste documento.

## 1. Antes de começar

| Preparo | Por quê |
|---|---|
| **Acordar o backend 5 minutos antes**, abrindo o endereço publicado e esperando a resposta | O plano gratuito do Render suspende o serviço após 15 minutos sem uso, e a primeira resposta levou **176 s** na medição da Sprint 9. É o risco **R7** do Documento de Visão. Sem esse preparo, a primeira tela da apresentação fica em branco por quase três minutos |
| Abrir o navegador já na tela de login, **sem sessão ativa** | O CT-01 começa pela recusa de credencial inválida |
| Deixar uma segunda aba com o **resultado da CI** no GitHub Actions | Evidência do CT-09, sem precisar rodar os testes na hora |
| Ter à mão as credenciais do `aluno1@cancha.test` e do `aluno2@cancha.test` | A senha está no README do repositório |
| Conferir que **MDS tem pelo menos uma entrega pendente** | O CT-07 depende de haver uma entrega para concluir ao vivo |
| Abrir o **DevTools na aba Rede**, minimizado | Entra em cena só no CT-08 |

**Contingência (R7):** se o ambiente publicado não responder, apresentar pelo ambiente local com `docker compose up`. A decisão precisa ser tomada antes de começar, não no meio da demonstração.

## 2. Sequência da demonstração

### Bloco 1 — Entrada no sistema (CT-01)

**O que fazer:** na tela de login, entrar primeiro com uma senha errada. Depois, entrar com a senha correta do `aluno1`.

**O que dizer:** que o sistema distingue a credencial inválida sem revelar qual dos dois campos está errado, e que as telas internas são protegidas.

**O que o professor deve ver:** a mensagem "E-mail ou senha inválidos", permanecendo no login; em seguida, o Início carregando.

> **Se quiser reforçar:** colar o endereço do Início numa aba anônima, sem sessão, e mostrar que o sistema devolve ao login. É o passo 5 do CT-01 e demonstra a proteção de rota, não só a tela de erro.

### Bloco 2 — Início e disciplinas (CT-02)

**O que fazer:** percorrer o Início com o mouse, sem clicar, apontando os cinco cards de disciplina e a lista de próximas entregas.

**O que dizer:** que as disciplinas vêm das matrículas do aluno autenticado, e que outro aluno vê outro conjunto.

**O que o professor deve ver:** cinco cards — Compiladores, Gestão e Produção da Qualidade, Projeto Integrador em Engenharia, Teoria dos Números e Métodos de Desenvolvimento de Software.

### Bloco 3 — Navegação em até 3 cliques (CT-04)

**O que fazer:** este é o bloco que exige mais disciplina de execução. **Contar os cliques em voz alta** ao ir do Início até a página de MDS.

**O que dizer:** que o limite de 3 cliques é o requisito **REQ-02**, nascido do problema de usabilidade que motivou o produto, e que ele é medido, não suposto — é a métrica **M6**, que na rodada 1 de usabilidade ficou em 2, 2 e 1 clique com os três participantes.

**O que o professor deve ver:** a disciplina abrindo em 2 cliques.

> **Observação honesta, se perguntarem:** um dos participantes da rodada 1 chegou em **1 clique**, por um caminho que o roteiro não previa — o banner da matéria na própria tela inicial. Vale mencionar: mostra que a medição encontrou comportamento real, não só o esperado.

### Bloco 4 — Página da disciplina (CT-03)

**O que fazer:** já em MDS, mostrar a lista de entregas e, depois, abrir o primeiro material de apoio.

**O que dizer:** que as entregas saem ordenadas por prazo, com as atrasadas em destaque no topo, e que o material abre em nova aba.

**O que o professor deve ver:** entregas com título, tipo, prazo e situação, as atrasadas destacadas; o material abrindo em outra aba.

### Bloco 5 — Agenda e o filtro por matéria (CT-05)

**O que fazer:** abrir a Agenda. Passar pelas vistas disponíveis (Mês, Semana, Lista e Quadro). Em uma delas, **desmarcar uma matéria no filtro**; depois deixar só duas marcadas. Com o filtro ativo, **arrastar um cartão de coluna**. Por fim, limpar o filtro.

**O que dizer:** que o filtro vale em todas as vistas e que mover o cartão grava a situação sem perder o filtro — foi exatamente o ponto que o CT-05 passou a cobrir na Sprint 9.

**O que o professor deve ver:** a matéria desmarcada desaparecendo, a ordem por prazo mantida, o cartão mudando de coluna com o filtro preservado.

> **Este é o bloco mais forte da demonstração.** Reúne a US04a, a US04b e a US05a numa interação só, e é a tela mais trabalhada do produto. Se o tempo apertar, é o último a ser cortado.

### Bloco 6 — Anotações, nas duas formas de ver (CT-06)

**O que fazer:** dentro de MDS, criar uma anotação e editá-la. Depois, abrir a tela de **Anotações** no menu, onde aparecem as anotações de todas as matérias.

**O que dizer:** que a US06 tem as duas formas de consulta — o caderno da disciplina e a visão geral — e que a anotação é privada do aluno.

**O que o professor deve ver:** a anotação criada com data, o texto editado salvo, e a mesma anotação aparecendo na tela geral identificada pela matéria.

> **Entregue na Sprint 10**, back-end e front-end (migration V10, PR #203 e PR #196). É a funcionalidade mais recente do produto — vale dizer isso.

### Bloco 7 — Progresso calculado ao vivo (CT-07 e CT-10)

**O que fazer:** antes de clicar, **ler em voz alta** o progresso atual de MDS e o do semestre. Então concluir uma entrega pendente. Ler os dois valores de novo.

**O que dizer:** que o progresso é derivado, não armazenado: é concluídas ÷ total × 100, recalculado a cada conclusão, e que a conclusão é individual — a mesma entrega pode estar concluída para um aluno e pendente para outro.

**O que o professor deve ver:** as duas barras subindo **sem recarregar a página**.

Este bloco fecha o **CT-10** (fluxo completo: login → disciplina → entrega → conclusão → progresso), que a essa altura já foi percorrido inteiro pela sequência da apresentação.

### Bloco 8 — Integração front-end e API (CT-08)

**O que fazer:** abrir o DevTools na aba **Rede** e recarregar o Início. Apontar a chamada `GET /disciplinas` respondendo **200** com 5 itens. Concluir outra entrega e mostrar a chamada de alteração respondendo 200.

**O que dizer:** que a tela não tem dado fixo no código: tudo que aparece veio da API, com JWT no cabeçalho.

> **Bloco técnico.** Se o professor já estiver satisfeito com a demonstração funcional, pode ser resumido a uma única chamada. Mas é a evidência mais direta de que front e back estão realmente integrados.

### Bloco 9 — Testes automatizados (CT-09)

**O que fazer:** mostrar a aba já aberta com o resultado da CI no GitHub Actions.

**O que dizer:** que o CT-09 roda em toda integração contínua, com JUnit 5 e Mockito no back-end e Vitest no front-end, e que a cobertura é medida por JaCoCo.

**O que o professor deve ver:** a execução verde, com os testes do back-end e do front-end.

## 3. Se houver tempo: resultados dos testes com usuários

Vale reservar dois minutos para o que não aparece na tela. A rodada 1 de usabilidade, na Sprint 9, com três estudantes de EaD:

| Resultado | Valor |
|---|---|
| **Nota SUS** | **81,67** — faixa "excelente" na escala de Bangor, Kortum e Miller (2009) |
| **Taxa de sucesso (M8)** | 83,3% ou 94,4%, conforme o critério de ajuda; meta de 80% atingida nas duas leituras |
| **Leitura do progresso (M10)** | 100% de acerto |
| **Problemas encontrados (M12)** | 4, nenhum grave |

Dois dos problemas encontrados **geraram correções já no produto** (PR #196), e dois viraram issues (#200 e #201). O detalhamento está em [resultados da rodada 1 de usabilidade](../metricas/rodada-1-usabilidade.md).

É um ponto forte: mostra que o grupo mediu usabilidade com gente de fora e agiu sobre o resultado, em vez de só afirmar que o sistema é fácil de usar.

## 4. O que não demonstrar, e o que dizer se for perguntado

Quatro casos de teste do roteiro **não têm o que demonstrar**, porque as funcionalidades não entraram no produto. Conhecer o motivo de cada uma evita hesitação na hora da pergunta.

| Caso | Funcionalidade | Situação |
|---|---|---|
| **CT-11** (parcial) | Criação de conta **com escolha de perfil** | A criação de conta funciona e está publicada — foi usada pelos três participantes da rodada 1. A **escolha de perfil** (#222) não entrou |
| **CT-12** | Criar disciplinas próprias (US13b) | Não entrou. O `POST /disciplinas` não existe: o controlador só tem o `GET` |
| **CT-13** | Representante Escolar (US11) | Não entrou |
| **CT-14** | Administrador (US12) | Não entrou |

**O que dizer:** que os três perfis estão **modelados** na arquitetura — a classe `Usuario` é especializada em `Aluno`, `RepresentanteEscolar` e `AdministradorSistema`, com as duas últimas marcadas como previstas no diagrama de classes — e que as histórias US11 e US12 foram escritas com critérios de aceitação e quebradas em tarefas na Sprint 10, mas não houve capacidade para implementá-las no encerramento do semestre. O produto entregue cobre o **perfil Aluno por inteiro**, que é o escopo do problema que o cAnCHA se propôs a resolver.

Os casos CT-11 a CT-14 estão escritos e versionados no roteiro de testes: a documentação de teste está pronta para as funcionalidades, o que falta é a implementação.

**Sobre a rodada 2 de usabilidade:** foi cancelada por falta de disponibilidade da equipe no encerramento do semestre — o risco **R1** do Documento de Visão, registrado na #204. O projeto encerra com uma rodada de testes com usuários, e essa limitação está registrada no próprio relatório da rodada 1, não escondida.

## 5. Divisão sugerida da fala

A sequência tem nove blocos. Uma divisão possível, se o grupo quiser dividir a condução:

| Quem | Blocos |
|---|---|
| Quem conduzir a demonstração funcional | 1 a 7 (login até progresso) |
| Quem conduzir a parte técnica | 8 e 9 (integração e testes) |
| Analista de Qualidade | Seção 3 (resultados de usabilidade) e as respostas da seção 4 |

O importante é que **uma pessoa só** fique com o mouse durante os blocos 1 a 7: a contagem de cliques do CT-04 e a sequência de telas perdem o sentido se a condução trocar de mão no meio.

## Referências

BANGOR, A.; KORTUM, P.; MILLER, J. Determining what individual SUS scores mean: adding an adjective rating scale. **Journal of Usability Studies**, v. 4, n. 3, p. 114-123, 2009.
