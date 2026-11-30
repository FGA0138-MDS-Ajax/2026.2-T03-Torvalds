# [Turma 3 Torvalds - cAnCHA]

# VISÃO DO PRODUTO E DO PROJETO

**Versão 1.7**

## Integrantes do Grupo

| Mat. | Nome | Função (responsabilidade) | Pontos de participação na elaboração |
| --- | --- | --- | --- |
| 231036800 | Gustavo Linhares Lima | Desenvolvedor | 13.5 |
| 232014469 | Jefferson de Souza Reis | Desenvolvedor | 12.5 |
| 242004967 | Pedro Lucas Souza Silva | Desenvolvedor | 12.5 |
| 242015719 | Thiago Kauã de Sousa Cardoso | Desenvolvedor | 12.5 |
| 251036440 | Eduardo Viana Ribeiro da Silva | Product Owner | 12.5 |
| 232014692 | João Lucas R. Cabral | Designer/QA | 15 |
| 232024554 | Ana Jullia B. M. Lopes | Scrum Master/QA | 12.5 |
| 241040341 | Pedro Henrique Galdino | Desenvolvedor | 9 |
| **Total de pontos** (devem fechar 100 pontos para toda a equipe) | | | **100** |

## Histórico de Revisões

| Data | Versão | Descrição | Autor |
| --- | --- | --- | --- |
| 30/09/2026 | 1.0 | Versão inicial do Documento de Visão. | Grupo Torvalds |
| 16/10/2026 | 1.1 | Alteração do nome do produto de “Folha Digital” para “cAnCHA” e reorganização das sprints | Ana Jullia |
| 09/11/2026 | 1.2 | Correções da avaliação do professor: tecnologia do back-end, papéis, ciclo de vida, critérios de aceitação, GQM e testes. | Ana Jullia / Eduardo |
| 11/11/2026 | 1.3 | Resultado da Sprint 7 na Sprint Review: entregáveis concluídos (100%) e release v0.1.0 publicada na main em 11/11, dois dias depois do previsto. | Eduardo |
| 16/11/2026 | 1.4 | Processo alinhado ao praticado, sem trabalho em pares; testes de usabilidade com 2 estudantes por sprint a partir da Sprint 9, com métricas M6 a M12 e risco R6 ajustados; M4 medida nos pull requests; Ponto de Controle e Review da Sprint 7 registrados; Tabela 1, backlog, calendário e roteiro de testes atualizados; novo risco R8; quadros citados no texto. | Eduardo |
| 19/11/2026 | 1.5 | Resultado da Sprint 8 registrado na Tabela 1, conforme a Review (ata 9): a US04b não foi entregue e passou para a Sprint 9 pelo critério 3 de replanejamento, com cenário, backlog e calendário de testes ajustados. Registro do replanejamento da Sprint 6 feito na v1.2: o plano passou de 11 para 10 sprints, e o login e as telas Início e Matérias passaram para a Sprint 7. Remissão da seção 2.1 corrigida. As versões 1.0 e 1.1 foram elaboradas antes de o documento entrar no repositório, em 30/10/2026. Retirada a estimativa em pontos de história, que o grupo não pratica (DEF-014): a DoR, o risco R3 e os critérios 1, 3 e 4 de replanejamento deixam de citar pontos, e a M2 passa a medir as tarefas concluídas. | Eduardo |
| 23/11/2026 | 1.6 | Decisões da Planning da Sprint 9 (19/11): US04b aceita, com o critério de aceitação ajustado ao protótipo; criação de conta (US13a e US13b) no backlog como item 13, com o cenário CEN-08 e o perfil Aluno atualizado; rodada 1 de usabilidade com 3 estudantes, depois de a criação de conta estar publicada, na seção 5.1, no risco R6 e na Tabela 1; Tabela 1 com o escopo da Sprint 9 e as datas de apresentação do software; desempenho identificado como REQ-13 na seção 6.1. Complemento ao roteiro de testes (seção 6.2), entregue depois do merge da v1.6 (#170): CT-05 passa a verificar o filtro por matéria em todas as vistas da Agenda e novo CT-11 para a criação de conta; a tarefa T4 do procedimento de usabilidade passa a pedir a porcentagem concluída de uma matéria, redação definida na Sprint 8 e aplicada aqui. | Eduardo / João Lucas |
| 30/11/2026 | 1.7 | Resultado da Sprint 9 registrado na Tabela 1, conforme a Review (ata 11) e o registro de métricas consolidado (#176): US04b e US13a aceitas (M1 de 100%) e 11 de 20 tarefas concluídas (M2 de 55%). Sprint 10 na Tabela 1 com o que foi entregue até o congelamento do código. Perfis Administrador e Representante Escolar implementados (Quadro 4), com os cenários CEN-06 e CEN-07 e as histórias US11 e US12 no backlog, com critérios de aceitação. Anotações divididas em US06a e US06b, consultadas dentro de cada matéria e reunidas na tela Anotações. Escolha de perfil acrescentada à US13a. US13b retirada do escopo por decisão do PO (30/11) e registrada em Fora desta versão. Riscos R1 e R7 atualizados. Incorporadas a esta versão as mudanças da #227: CT-06 e CT-11 atualizados, CT-12 a CT-14 novos e o cancelamento da rodada 2 de usabilidade. | Eduardo / João Lucas |

## Sumário

- [1 VISÃO GERAL DO PRODUTO](#1-visão-geral-do-produto)
  - [1.1 Problema](#11-problema)
  - [1.2 Declaração de Posição do Produto](#12-declaração-de-posição-do-produto)
  - [1.3 Objetivos do Produto](#13-objetivos-do-produto)
  - [1.4 Tecnologias a Serem Utilizadas](#14-tecnologias-a-serem-utilizadas)
- [2 VISÃO GERAL DO PROJETO](#2-visão-geral-do-projeto)
  - [2.1 Ciclo de vida do projeto de desenvolvimento de software](#21-ciclo-de-vida-do-projeto-de-desenvolvimento-de-software)
  - [2.2 Organização do Projeto](#22-organização-do-projeto)
  - [2.3 Planejamento das Fases e/ou Iterações do Projeto](#23-planejamento-das-fases-eou-iterações-do-projeto)
  - [2.4 Matriz de Comunicação](#24-matriz-de-comunicação)
  - [2.5 Gerenciamento de Riscos](#25-gerenciamento-de-riscos)
  - [2.6 Critérios de Replanejamento](#26-critérios-de-replanejamento)
- [3 PROCESSO DE DESENVOLVIMENTO DE SOFTWARE](#3-processo-de-desenvolvimento-de-software)
- [4 DECLARAÇÃO DE ESCOPO DO PROJETO](#4-declaração-de-escopo-do-projeto)
  - [4.1 Backlog do produto](#41-backlog-do-produto)
  - [4.1.1 Elicitação dos requisitos](#411-elicitação-dos-requisitos)
  - [4.2 Perfis](#42-perfis)
  - [4.3 Cenários](#43-cenários)
  - [4.4 Tabela de Backlog do produto](#44-tabela-de-backlog-do-produto)
- [5 MÉTRICAS E MEDIÇÕES](#5-métricas-e-medições)
  - [5.1 GQM de medições](#51-gqm-de-medições)
- [6 TESTES DE SOFTWARE](#6-testes-de-software)
  - [6.1 Estratégia de testes](#61-estratégia-de-testes)
  - [6.2 Roteiro de teste](#62-roteiro-de-teste)
- [REFERÊNCIAS](#referências)

---

# 1 VISÃO GERAL DO PRODUTO

## 1.1 Problema

O problema se insere no contexto acadêmico do Ensino a Distância (EaD), modalidade ofertada por instituições como a UnB e que, em 2024, passou a concentrar 50,7% das matrículas de graduação do país (INEP, 2025). Nesse cenário, a relação do aluno com o curso acontece quase toda dentro do Ambiente Virtual de Aprendizagem (AVA) e de outros sistemas acadêmicos, e é por meio deles que ele localiza conteúdos, acompanha atividades e prazos e percebe o próprio avanço. Esse público é formado por estudantes de perfis variados, incluindo candidatos de programas como o Vestibular 60+ ou usuários com baixo conhecimento de tecnologia.

É justamente nessa organização que está o problema: estudantes em ambientes de EaD podem enfrentar dificuldades para localizar conteúdos, acompanhar atividades, identificar prazos e compreender seu progresso, devido à forma como as informações e interações são organizadas no ambiente. Estudantes da modalidade já apontaram dificuldades de usabilidade no AVA como fator ligado à desistência (AMBIENTES, 2025), o que revela uma oportunidade de desenvolvimento de software voltado à experiência do aluno. Para esclarecer as causas desse problema, o grupo utilizou o diagrama de Ishikawa apresentado na Figura 1.

**Figura 1 – Diagrama de Ishikawa do problema de navegação no EaD**

![Diagrama de Ishikawa: efeito "Aluno EaD se perde e perde prazos". Causas superiores: Navegação (menus muito profundos; caminho longo à tarefa), Pendências (prazos sem visão única; pendências dispersas), Sistemas (vários sistemas; informação espalhada). Causas inferiores: Aluno EaD (depende só do AVA; sem apoio presencial), Carga cognitiva (atenção desviada; menos foco no conteúdo), Acompanhamento (controle manual; progresso invisível).](imagens/figura1-ishikawa.png)

*Fonte: elaborado pelo grupo (2026)*

O efeito analisado, à direita do diagrama, é o aluno de EaD que se perde na navegação e perde prazos. Na parte superior estão as causas ligadas à plataforma. Em Navegação, menus profundos e caminhos longos obrigam o aluno a atravessar vários níveis até a tarefa, e hierarquias mais profundas aumentam o risco de o usuário se perder (ZAPHIRIS; KURNIAWAN; ELLIS, 2003). Em Pendências, a ausência de uma visão única de prazos e atividades impede que o aluno saiba, de relance, o que precisa entregar. Em Sistemas, o uso de vários sistemas acadêmicos espalha essa informação entre plataformas.

Na parte inferior estão as causas ligadas à rotina do aluno e ao esforço gerado. Em Aluno EaD, a dependência quase total do AVA e a ausência de apoio presencial fazem com que qualquer dificuldade na plataforma recaia diretamente sobre o estudante. Em Carga cognitiva, informações espalhadas aumentam a carga cognitiva extrínseca e reduzem a atenção disponível para aprender (COGNITIVE..., 2026). Em Acompanhamento, o controle manual e a falta de visibilidade do progresso deixam o aluno sem uma noção clara de quanto já concluiu, transferindo para ele a tarefa de organizar prazos e avanço por fora.

A leitura do diagrama mostra que a maioria das causas é estrutural: não depende do esforço do aluno, e sim de como a informação é organizada. O problema se concentra, portanto, em dois gargalos: a alta profundidade de navegação (excesso de cliques) e a falta de centralização visual das pendências, dos prazos e do progresso. Por serem causas de organização da informação, a resposta mais direta é um software que reorganize essa informação a partir da perspectiva do aluno.

A solução proposta é um software de visualização de tarefas e acompanhamento de atividades e prazos, com foco em diminuir a quantidade de cliques do usuário. O produto facilita a gestão de tarefas e de tempo, oferecendo uma interface intuitiva que auxilia o aluno a encontrar conteúdo, prazos e progresso usando o modelo mental de um caderno. Cada recurso responde a uma causa identificada no diagrama: o acesso direto às disciplinas reduz a profundidade de navegação; a agenda unificada de entregas centraliza pendências e prazos hoje dispersos entre sistemas; e o painel de progresso, alimentado pelas atividades que o aluno marca como concluídas, mostra quanto ele já avançou em cada disciplina e no período letivo. Com isso, espera-se que o aluno encontre o que precisa com menos passos e menos esforço, acompanhe seus prazos sem controles paralelos e tenha clareza sobre o próprio progresso.

## 1.2 Declaração de Posição do Produto

O Quadro 1 resume a posição do produto: a quem se destina, que necessidade atende e em que se diferencia das alternativas atuais.

**Quadro 1 – Declaração de posição do produto**

| | |
| --- | --- |
| **Para:** | estudantes de EaD |
| **Necessidade:** | Uma plataforma que simplifica a gestão de atividades curriculares, facilitando o acesso às tarefas, a visualização de prazos e a compreensão do progresso dos trabalhos executados (desempenho do discente ao longo do período letivo / estudo). |
| **O (nome do produto):** | Uma aplicação web chamada cAnCHA. |
| **Que:** | Organiza a vida acadêmica do aluno como um caderno físico, possui agenda unificada de entregas (estilo kanban) e painel de progresso, possui fácil acesso às disciplinas em no máximo 3 cliques. |
| **Ao contrário:** | Baixo rendimento escolar para pessoas com dificuldades de navegação em plataformas já existentes; dispersão de responsabilidades entre diferentes softwares (exemplo: Aprender3, SIGAA, Notion), dificultando ainda mais a jornada estudantil. |
| **Nosso produto:** | Modelo mental de um caderno, facilitando a compreensão do usuário e garantindo uma maior adesão ao software, proporcionando um painel centralizado na experiência do usuário (UX) |

*Fonte: elaborado pelo grupo (2026)*

## 1.3 Objetivos do Produto

Simplificar a gestão de atividades curriculares, facilitando o acesso do estudante às tarefas, a visualização de prazos e a entrega de trabalhos.

**Objetivos Específicos:**

1. Reduzir a quantidade de cliques necessários para localizar tarefas e materiais de aula;
2. Centralizar as pendências e datas limite em um painel visual e dinâmico;
3. Exibir indicadores de progresso por disciplina para auxiliar a gestão de tempo do discente.

**Objetivo Secundário:**

1. Paralelamente, a aplicação ainda permite que o usuário mantenha anotações e registros dos conteúdos assimilados.

## 1.4 Tecnologias a Serem Utilizadas

**Ferramentas de Desenvolvimento e Design:**
IntelliJ IDEA ou VS Code para codificação; Figma para o protótipo das telas; Git e GitHub para versionamento, issues e revisão por pull request; GitHub Actions para a integração contínua; Trello para o Product Backlog e o Sprint Backlog; Microsoft Teams para as reuniões.

**Interface/Front-end:**
React com Vite, em JavaScript, como aplicação de página única (SPA); ESLint e Prettier para o padrão de código.

**Back-end/API:**
Java 21 com Spring Boot, expondo uma API REST; Spring Security com tokens JWT para autenticação; Spring Data JPA para o acesso aos dados; Maven para o build.

**Banco de dados:**
PostgreSQL, com o esquema versionado por migrações Flyway; banco H2 em memória nos testes automatizados.

**Execução e publicação:**
Docker e Docker Compose no ambiente local; Render para publicar o front-end e o back-end, e Neon para o PostgreSQL publicado.

---

# 2 VISÃO GERAL DO PROJETO

## 2.1 Ciclo de vida do projeto de desenvolvimento de software

O projeto adota uma metodologia ágil, instanciada em um ciclo de vida híbrido, iterativo e incremental baseado em Scrum e Extreme Programming (XP), com sprints semanais. A Figura 2 mostra como essa escolha se desdobra, da metodologia ao processo, aos procedimentos, aos métodos e às ferramentas.

**Figura 2 – Metodologia de desenvolvimento do projeto cAnCHA**

![Metodologia (Ágil: entregar cedo e ajustar a cada validação) suporta a escolha do Processo (Scrum + XP: iterativo e incremental, sprints semanais), orientado por Procedimentos (DoR, planejamento, daily, revisão e DoD), suportado por Métodos (histórias de usuário, testes automatizados, integração contínua, revisão de código) e Ferramentas (GitHub, Trello, Microsoft Teams, IntelliJ ou VS Code, Figma).](imagens/figura2-metodologia.png)

*Fonte: elaborado pelo grupo (2026)*

A metodologia ágil foi escolhida porque o problema é de usabilidade: não basta especificar a interface antes, é preciso verificar com frequência se ela de fato reduz passos e deixa prazos e progressos claros. Uma abordagem ágil permite entregar cedo e ajustar o produto a cada validação, em vez de fixar todos os requisitos no início.

Como processo, adota-se um ciclo de vida híbrido, iterativo e incremental fundamentado em Scrum e XP. Na fase de iniciação (Sprint 1), a equipe mapeou o problema com o diagrama de Ishikawa, elaborou este Documento de Visão e iniciou o Product Backlog. A partir da Sprint 2, cada ciclo passa a gerar incrementos do software. O Scrum organiza o trabalho em sprints semanais, com planejamento no início e revisão e retrospectiva no fim, o que viabiliza o refinamento contínuo do backlog. Cada sprint gera um incremento funcional do software, que acrescenta valor ao produto e é avaliado ao fim da sprint. O XP complementa o Scrum com práticas técnicas que mantêm o código estável entre uma entrega e outra. A sprint semanal permite que cada ajuste de interface chegue rapidamente à validação e se encaixa no ritmo do semestre.

Nos procedimentos, uma história de usuário só entra na sprint quando atende à Definição de Preparado (*Definition of Ready*): possui critérios de aceitação verificáveis e escopo delimitado pelo Dono do Produto, pequeno o suficiente para ser concluído em uma semana. Cada sprint começa com a seleção das histórias mais prioritárias do backlog e termina com a revisão do incremento produzido, em que o Dono do Produto, representando o aluno, valida as entregas (seção 2.2). Além dessa validação semanal, a partir da Sprint 9 a equipe realiza, em cada sprint, uma rodada de testes de usabilidade com dois estudantes (seção 5.1), verificando na prática se a interface reduz os passos até a tarefa e deixa prazos e progressos claros. Ao longo da sprint, a equipe realiza reuniões semanais para acompanhar o andamento e identificar impedimentos. Uma história só é considerada concluída, conforme a Definição de Pronto (*Definition of Done*), quando seus testes passam na integração contínua, critério acompanhado pelo Analista de Qualidade.

Os métodos adotados são as histórias de usuário, que descrevem cada funcionalidade do ponto de vista do aluno (por exemplo, ver em uma única tela todos os prazos da semana); os testes automatizados, que verificam cada funcionalidade entregue; e a integração contínua, que executa esses testes a cada alteração enviada ao repositório. A programação em pares, prática comum do XP, não foi adotada nesta versão do projeto; em seu lugar, a qualidade do código é assegurada pela revisão de código, realizada por meio das inspeções de código atribuídas ao Analista de Qualidade (seção 2.2).

Quanto às ferramentas, o código é versionado no GitHub, que também concentra a integração contínua do projeto. O Product Backlog e o Sprint Backlog são gerenciados no Trello, o que dá transparência ao andamento de cada sprint, e as reuniões semanais acontecem pelo Microsoft Teams. A codificação é feita no IntelliJ IDEA ou no VS Code, a critério de cada integrante, e o design e a prototipação das telas são feitos no Figma.

## 2.2 Organização do Projeto

O Quadro 2 apresenta os papéis do projeto, as atribuições de cada um e quem os exerce.

**Quadro 2 – Organização da equipe do projeto**

| Papel | Atribuições | Responsável | Participantes |
| --- | --- | --- | --- |
| Product Owner | Definir e comunicar a Meta do Produto; escrever, ordenar e refinar o Product Backlog; escrever os critérios de aceitação; aceitar ou recusar as entregas na Sprint Review; representar o aluno junto ao time. | Eduardo | Eduardo |
| Scrum Master | Garantir que os eventos aconteçam e cumpram seu objetivo; conduzir a Planning, a Review e a Retrospectiva; remover impedimentos; cuidar do processo e ensiná-lo ao time; manter o Trello e o GitHub organizados. | Ana Jullia | Ana Jullia |
| Desenvolvedores | Montar o plano da sprint; codificar o produto e os testes; revisar o código dos colegas; refatorar; cumprir a DoD; participar da daily. | Todos | Ana Jullia, Eduardo, Gustavo, Jefferson, João Lucas, Pedro Lucas, Pedro Henrique e Thiago |
| Designer | Projetar as telas e a experiência do usuário no Figma; manter o protótipo atualizado e ligado às issues; apoiar o front-end. | João Lucas | João Lucas |
| Analista de Qualidade | Manter o roteiro de testes; verificar o cumprimento da DoD; conduzir as inspeções de código; registrar defeitos e coletar as métricas de qualidade. | João Lucas | Ana Jullia e Pedro Lucas |
| Cliente | Responder ao questionário e participar dos testes de usabilidade; representado pelo PO. | Estudantes de EaD convidados | - |

*Fonte: elaborado pelo grupo (2026)*

## 2.3 Planejamento das Fases e/ou Iterações do Projeto

O planejamento foi estruturado em uma sprint de inicialização de duas semanas, seguida de nove sprints semanais, de quinta a quarta-feira, conforme o ciclo de vida da seção 2.1. A Tabela 1 apresenta, para cada sprint, a meta, as datas, os entregáveis, os marcos de avaliação da disciplina, os responsáveis e o percentual de conclusão.

O percentual é atualizado na Sprint Review de cada sprint, e toda mudança de escopo ou de data segue os critérios da seção 2.6 e é registrada no histórico de revisões. A integração entre front-end e API acontece dentro de cada história, a partir da Sprint 7; não há sprint exclusiva de integração.

**Tabela 1 – Planejamento das fases e iterações do projeto**

| Sprint | Produto (Entrega) | Data Início | Data Fim | Entregável(eis) | Marcos e eventos | Responsáveis | % conclusão |
| --- | --- | --- | --- | --- | --- | --- | --- |
| Sprint 1 | Definição do Produto | 16/09/26 | 30/09/26 | Documento de Visão, Backlog inicial, Ishikawa | Entrega do Doc de Visão | Todos | 100% |
| Sprint 2 | Documento de Arquitetura | 01/10/26 | 07/10/26 | Documento de Arquitetura | - | Todos | 100% |
| Sprint 3 | Apresentar Doc. Visão | 08/10/26 | 14/10/26 | Apresentação do Doc. de Visão, GQM | Apresentação | Todos | 100% |
| Sprint 4 | Apresentar Doc. Arquitetura | 15/10/26 | 21/10/26 | Apresentação do Doc. de Arquitetura | Apresentação; prova | Todos | 100% |
| Sprint 5 | Prototipar as telas | 22/10/26 | 28/10/26 | Protótipo no Figma | - | DEV, QA, DES | 100% |
| Sprint 6 | Base técnica e disciplinas | 29/10/26 | 04/11/26 | Estrutura do back-end, banco, CI, deploy, GET/disciplinas, autenticação no back-end | Escopo replanejado na v1.2 (10/11): o plano anterior, de 11 sprints, previa também o login e as telas Início e Matérias, que passaram para a Sprint 7, e o plano passou a ter 10 sprints. As pendências registradas nas atas 7 e 8 foram concluídas durante a Sprint 7, e a milestone foi fechada em 10/11 | DEV, QA, SM | 100% do escopo replanejado |
| Sprint 7 | Primeira versão utilizável pelo aluno | 05/11/26 | 11/11/26 | Tela de login, Início com disciplinas e próximas entregas, página da disciplina com entregas e materiais, Agenda Kanban, Visão v1.2; concluir entrega e progresso por disciplina, adiantados da Sprint 8 | Releases v0.1.0 e v0.1.1 na main em 11/11 (prevista para 09/11); Ponto de Controle em 11/11, sem apontamentos significativos; Review feita presencialmente em sala | Todos | 100% |
| Sprint 8 | Agenda filtrada e documentação alinhada | 12/11/26 | 18/11/26 | Filtro por disciplina na Agenda (US04b, adiantada da Sprint 9); documentação sem trabalho em pares; registro das métricas das Sprints 6 e 7; Visão v1.4; Documento de Arquitetura com a correção do professor; reexecução de CT-03, CT-04, CT-05 e CT-07 | Inspeção mútua entre os grupos em 16/11 (Perlman: aprovado com ressalvas); Review em 18/11 ([ata 9](atas-reuniao/ata-reuniao-9.md)): US04b não entregue e levada para a Sprint 9 pelo critério 3 de replanejamento; três PRs de tarefas integrados à developer em 18/11 (#115, #141 e #142); a US04b foi aceita depois, na Planning da Sprint 9, em 19/11 | Todos | 83% (5 de 6 entregáveis) |
| Sprint 9 | Validação e ajustes | 19/11/26 | 25/11/26 | Criação de conta (US13a); testes de usabilidade com 3 estudantes (rodada 1), depois de a criação de conta estar publicada; reparos dos defeitos da inspeção; Visão v1.6 e Documento de Arquitetura v1.4; US13b, se couber | Planning em 19/11: US04b aceita, com o critério ajustado ao protótipo; rodada 1 de usabilidade em 25/11, com SUS de 81,67; Review em 25/11 ([ata 11](atas-reuniao/ata-reuniao-11.md)): US13a aceita; o CT-11 encontrou o defeito D3, corrigido em 26/11 (PR #198); a US13b não coube e passou para a Sprint 10 | Todos | 100% das histórias (2 de 2); 55% das tarefas (11 de 20) |
| Sprint 10 | Entregar o produto | 26/11/26 | 02/12/26 | Anotações (US06a e US06b); Representante Escolar (US11) e Administrador (US12), com a escolha de perfil no cadastro (US13a); matérias gerais na carga de exemplo; correções da rodada 1 de usabilidade; execução de CT-01 a CT-14; Visão v1.7 e Documento de Arquitetura v1.5; congelamento do código e release v1.0.0 | Planning feita de forma assíncrona (#228); a rodada 2 de usabilidade foi cancelada (#204); congelamento do código em 29/11; US13b retirada do escopo por decisão do PO em 30/11; aceite da US06a, da US06b, da US11 e da US12 em 30/11; apresentação do software rodando em 30/11; Review e retrospectiva final em 02/12 | Todos | Em andamento (percentual na Review de 02/12) |

*Fonte: elaborado pelo grupo (2026)*

*(Aliases): PO = Product Owner; SM = Scrum Master; DEV = Desenvolvedores; DES = Designer; QA = Analista de Qualidade.*

## 2.4 Matriz de Comunicação

O Quadro 3 reúne os eventos do projeto, com objetivo, participantes, condução, frequência, canal e forma de registro.

**Quadro 3 – Matriz de comunicação**

| Evento | Objetivo | Participantes | Quem conduz | Quando | Canal | Registro |
| --- | --- | --- | --- | --- | --- | --- |
| Sprint Planning | Definir a Meta da Sprint, escolher as histórias e dividir as tarefas | Todos | Scrum Master, o PO apresenta as prioridades | Quinta-feira, início da sprint, até 1h30 | Teams | Ata em docs/atas-reunião; cartões no Trello; issues e milestone no GitHub |
| Daily assíncrona | Cada um responde: o que eu fiz, o que eu vou fazer, o que me impede | Devs | Cada desenvolvedor; o SM acompanha os impedimentos | Segunda a sexta, até as 12h | Teams ou Grupo no WhatsApp | A própria mensagem; impedimentos viram comentário no cartão |
| Reunião semanal de acompanhamento | Atividades em andamento, riscos, compromissos, pendências e indicadores | Todos | Scrum Master | Uma vez por semana, no meio da sprint, 30min | Teams | Relatório de situação e ata (transcrição do Teams) |
| Refinamento do Backlog | Detalhar, dividir e estimar as próximas histórias; escrever critérios de aceitação | PO e Devs | PO | Uma vez por semana, antes da Planning, 30 min | Teams | Backlog do produto atualizado no Trello |
| Sprint Review | Mostrar o incremento rodando; o PO aceita ou recusa cada história; atualizar o backlog e cronograma | Todos | PO | Quarta-feira, fim da sprint, até 1h | Teams | Ata; percentual na Tabela 1; histórias aceitas fechadas |
| Retrospectiva | Avaliar como o time trabalhou e melhorar | Todos | Scrum Master | Quarta-feira, depois da Review, até 45min | Teams | Ata; cada melhoria vira um cartão com responsável |

*Fonte: elaborado pelo grupo (2026)*

## 2.5 Gerenciamento de Riscos

Os riscos são avaliados em duas escalas de 1 a 3. Probabilidade: 1 = Improvável; 2 = pode acontecer; 3 = deve acontecer. Impacto: 1 = atrasa uma tarefa; 2 = atrasa uma história; 3 = compromete uma entrega avaliada (como o Ponto de Controle). A exposição é o produto das duas notas (1 a 2 = baixa; 3 a 4 = média; 6 a 9 = alta).

- **R1: Atraso por outras disciplinas (Exposição 6, alta).** Ocorreu na Sprint 10, com as provas e entregas das outras disciplinas na última semana (ata 11): a contingência foi aplicada, e tarefas de alguns integrantes foram assumidas por outros para cumprir o congelamento do código. Mitigação: informar provas na Planning; tarefas de até dois dias. Contingência: outro integrante do grupo assume a tarefa; o PO move itens Should/Could. Responsável: Scrum Master.
- **R2: Dificuldade técnica (Spring Boot, React, JWT) (Exposição 6, alta).** Mitigação: código de exemplo no repositório; tirar dúvidas com quem sabe. Contingência: apoio da monitoria; fatiar a história. Responsável: Scrum Master.
- **R3: Esforço subestimado (Exposição 6, alta).** Mitigação: na Planning, quebrar cada história em tarefas com responsável e prazo, e dividir a que não couber numa sprint. Contingência: mover Should/Could; registrar no cronograma. Responsável: PO.
- **R4: Requisitos pouco claros (Exposição 4, média).** Mitigação: critérios de aceitação antes da Planning. Contingência: congelar a história e registrar no backlog. Responsável: PO.
- **R5: Falta de dados acadêmicos reais (Exposição 6, alta).** Mitigação: carga inicial realista, sem dados pessoais. Contingência: cadastrar por migration antes dos testes. Responsável: PO.
- **R6: Poucos alunos para testes de usabilidade (Exposição 6, alta).** Ocorreu: o grupo não conseguiu os 5 estudantes previstos, e os testes passaram a ser feitos em rodadas pequenas, uma por sprint, a partir da Sprint 9. A rodada 1 foi realizada na Sprint 9, com 3 estudantes. A rodada 2, prevista para a Sprint 10, foi cancelada (motivo registrado na Review, conforme a #204): o projeto encerra com uma única rodada, e a limitação de número de participantes fica registrada no [resultado da rodada 1](metricas/rodada-1-usabilidade.md). Mitigação aplicada: sessões remotas de até 20 min, com participantes confirmados na sprint anterior. Responsável: Analista de Qualidade.
- **R7: Serviço gratuito fora do ar na apresentação (Exposição 6, alta).** No plano gratuito, o Render desliga o backend depois de 15 minutos sem uso, e o primeiro acesso seguinte chega a levar minutos. Mitigação: desde a Sprint 10, um monitor externo acessa o backend periodicamente e o mantém acordado (#215); no dia da apresentação, nenhum merge na `developer`, porque cada merge dispara um novo deploy; nas sessões de usabilidade, o serviço foi acordado 5 minutos antes. Contingência: apresentar pelo ambiente local. Responsável: Desenvolvedores.
- **R8: Ausência de um integrante (Exposição 6, alta).** Ocorreu na Sprint 7, quando as tarefas de um integrante foram assumidas pelo PO. Mitigação: tarefas pequenas; pull requests revisados por outra pessoa; README atualizado. Contingência: outro integrante assume a tarefa, como o grupo combinou; o Scrum Master registra na ata e o PO repactua a sprint. Responsável: Scrum Master.

## 2.6 Critérios de Replanejamento

O replanejamento do projeto será acionado sempre que desvios de cronograma, problemas técnicos ou eventos imprevistos comprometerem as entregas planejadas para a sprint ou release. Abaixo estão detalhados os critérios e gatilhos de replanejamento mapeados para o projeto:

### 1) Replanejamento por Risco de Calendário e Avaliações

- **Gatilho:** Redução na disponibilidade da equipe decorrente da sobreposição com avaliações acadêmicas de outras disciplinas.
- **Condição de Acionamento:** Quando a disponibilidade da equipe para a Sprint (integrantes e dias livres) for reduzida em mais de 30% devido ao calendário de provas.
- **Ação e Contingência:** O time redistribuirá as tarefas entre os membros disponíveis e acionará o Product Owner (PO) para repactuar a Sprint. A priorização utilizará a classificação MoSCoW para congelar ou remover Histórias de Usuário Should e Could, mantendo o foco exclusivo nas histórias essenciais Must Have.

### 2) Replanejamento por Incompatibilidade ou Bloqueio Técnico

- **Gatilho:** Dificuldades na integração entre tecnologias (Spring Boot + React) ou complexidade imprevista no desenvolvimento.
- **Condição de Acionamento:** Quando um Spike técnico (investigação arquitetural curta do XP) não solucionar a dúvida tecnológica no prazo estipulado ou uma História de Usuário permanecer bloqueada por mais de 2 dias úteis.
- **Ação e Contingência:** É solicitado suporte técnico à monitoria ou ao professor. Caso o impedimento persista, os desenvolvedores explicarão as consequências técnicas ao PO para negociar o fatiamento da tarefa, a simplificação do escopo técnico ou a substituição do item por outra demanda do backlog.

### 3) Replanejamento por Esforço Subestimado

- **Gatilho:** Identificação de que o esforço necessário para concluir uma História de Usuário é significativamente superior ao previsto na Planning, ocasionando atraso na entrega ou comprometimento das demais atividades da Sprint.
- **Condição de Acionamento:** Quando as tarefas de uma História de Usuário passarem do prazo combinado na Planning da Sprint, ou quando o desvio identificado indicar que a conclusão da história comprometerá a entrega dos demais itens planejados para a Sprint.
- **Ação e Contingência:** O time deverá reavaliar o que ainda cabe na Sprint e comunicar o impacto ao Product Owner. Os itens classificados como Should Have e Could Have poderão ser movidos para Sprints seguintes, priorizando a conclusão dos requisitos Must Have. A alteração deverá ser registrada no planejamento das fases e considerada na Planning das Sprints seguintes.

### 4) Replanejamento por Requisitos Pouco Claros ou Alterados

- **Gatilho:** Identificação de ambiguidades nos requisitos, critérios de aceitação insuficientes ou alterações no escopo de uma História de Usuário durante o desenvolvimento da Sprint.
- **Condição de Acionamento:** Quando uma alteração ou esclarecimento de requisito modificar o escopo, os critérios de aceitação ou o esforço previsto de uma História de Usuário após o início da Sprint, de modo que sua implementação não possa ser concluída conforme o planejamento original.
- **Ação e Contingência:** O escopo da Sprint em andamento será congelado em relação à História de Usuário afetada, e as alterações identificadas serão registradas no Product Backlog. O Product Owner deverá priorizar as novas demandas para a Sprint seguinte, evitando alterações que comprometam o objetivo da Sprint atual.

---

# 3 PROCESSO DE DESENVOLVIMENTO DE SOFTWARE

A equipe adota o Scrum como processo principal de desenvolvimento, complementado por práticas de Extreme Programming (XP) voltadas à qualidade técnica do código. Os papéis seguem a Seção 2.2, e os eventos seguem a Seção 2.4.

A engenharia de requisitos se organiza em quatro macro atividades:

1. **Elicitação e descoberta:** levantamento de necessidades por questionário com estudantes e brainstorming da equipe (Seção 4.1.1).
2. **Análise e consenso:** refinamento semanal das histórias entre o PO e o time, antes de cada Sprint Planning.
3. **Declaração:** histórias no formato "Como, quero, para", com critérios de aceitação no formato "Dado, quando, então" (Seção 4.4).
4. **Verificação e validação:** testes automatizados na integração contínua, aceite do PO na Sprint Review e testes de usabilidade com estudantes (Seção 6).

Cada história percorre o seguinte fluxo de desenvolvimento, detalhado no guia de contribuição do repositório:

1. O PO escreve e ordena a história no Product Backlog, com critérios de aceitação; o Designer liga a tela do Figma, quando houver.
2. Atendida a Definição de Preparado, a história entra na Sprint Planning, e o time a divide em tarefas.
3. Cada tarefa vira uma issue no GitHub, ligada à história e à milestone da sprint, com um responsável.
4. O responsável cria uma branch a partir da `developer`, escreve os testes e o código e faz commits no padrão Conventional Commits.
5. Ao terminar, abre um pull request para a `developer`; a integração contínua roda os testes do back-end e o lint, a formatação e o build do front-end.
6. Um integrante que não fez a tarefa revisa e aprova o código; o merge é feito por squash.
7. Na Sprint Review, o PO confere os critérios de aceitação no ambiente publicado: aceita e fecha a história, ou a recusa e ela volta ao backlog.
8. No fim da sprint, a `developer` é integrada à `main` por um pull request de release, marcado com uma tag de versão.

**Definição de Preparado (DoR).** Uma história só entra na sprint quando:

- está no formato "Como, quero, para", com o benefício explícito;
- tem critérios de aceitação no formato "Dado, quando, então";
- é pequena o bastante para ser concluída numa sprint, ou foi dividida;
- tem a tela no Figma ligada, quando tem interface;
- não depende de algo que ainda não existe, ou a dependência está na mesma sprint;
- tem o caso de teste correspondente identificado no roteiro (Seção 6.2).

**Definição de Pronto (DoD).** Um item só está pronto quando:

- o código foi integrado à `developer` por pull request;
- o pull request foi aprovado por um integrante que não participou da tarefa (revisão de código);
- a integração contínua passou: testes do back-end e lint, formatação e build do front-end;
- as regras novas têm testes automatizados;
- o PO conferiu os critérios de aceitação no ambiente publicado;
- a documentação foi atualizada quando necessário (README, Swagger, este documento);
- não há defeito aberto que impeça um critério de aceitação.

---

# 4 DECLARAÇÃO DE ESCOPO DO PROJETO

## 4.1 Backlog do produto

O Product Backlog do projeto cAnCHA consiste no conjunto de requisitos, funcionalidades e necessidades identificadas para o desenvolvimento do produto. Ele é utilizado como instrumento de organização e priorização do escopo, sendo refinado continuamente ao longo do desenvolvimento do projeto. A organização do backlog considera os perfis de usuários, os cenários funcionais e as histórias de usuário associadas a cada requisito.

A definição e o refinamento dos requisitos são realizados de forma colaborativa entre a equipe de desenvolvimento e o Product Owner (PO). Inicialmente, as necessidades são levantadas por meio de técnicas de elicitação e, posteriormente, analisadas e refinadas para que cada requisito possua escopo delimitado e critérios de aceitação verificáveis. Essa abordagem está alinhada ao processo de desenvolvimento adotado pelo projeto, no qual as histórias de usuário são refinadas e priorizadas antes de cada Sprint Planning.

Para a priorização dos requisitos, a equipe utiliza a classificação MoSCoW, dividindo-os em três categorias utilizadas no projeto: Must Have, Should Have e Could Have. A classificação possui as seguintes definições:

- **Must Have:** requisitos considerados essenciais para o funcionamento do produto e para o cumprimento de seus objetivos principais. A ausência desses requisitos compromete a entrega das funcionalidades fundamentais do cAnCHA.
- **Should Have:** requisitos importantes para o produto e que agregam valor significativo à experiência do usuário, mas que não impedem o funcionamento das funcionalidades essenciais caso sejam adiados para uma Sprint posterior.
- **Could Have:** requisitos desejáveis que complementam a experiência do usuário ou acrescentam funcionalidades ao produto, mas que possuem menor prioridade em relação aos requisitos Must Have e Should Have.

A classificação dos requisitos será utilizada durante o planejamento das Sprints para auxiliar a equipe na definição do escopo de cada ciclo. Em situações de redução de capacidade ou necessidade de replanejamento, os requisitos Should Have e Could Have poderão ser deslocados para Sprints posteriores, preservando a execução dos requisitos Must Have.

### 4.1.1 Elicitação dos requisitos

A elicitação dos requisitos do cAnCHA é realizada principalmente por meio de brainstorming e questionários, técnicas utilizadas para levantar necessidades relacionadas à experiência dos estudantes de EaD e identificar funcionalidades que possam contribuir para a organização das atividades acadêmicas.

O brainstorming é utilizado pela equipe para explorar ideias, identificar problemas e levantar possíveis funcionalidades para o produto de maneira colaborativa. Essa técnica contribui principalmente para a identificação inicial das necessidades e para a geração de alternativas de solução.

Os questionários são utilizados para obter informações diretamente relacionadas às necessidades e dificuldades dos usuários do sistema, permitindo identificar problemas relacionados à localização de conteúdos, acompanhamento de atividades, prazos e progresso acadêmico. Essas informações servem como base para o refinamento dos requisitos e para a validação das funcionalidades propostas.

Após a elicitação, os requisitos são analisados pela equipe e pelo Product Owner, sendo posteriormente formalizados como histórias de usuário acompanhadas de critérios de aceitação testáveis. Dessa forma, o backlog é mantido como um artefato evolutivo, podendo ser atualizado conforme novas necessidades sejam identificadas ou requisitos existentes sejam refinados. O detalhamento dos requisitos, suas respectivas prioridades, tipos e histórias de usuário associadas é apresentado na Seção 4.4.

## 4.2 Perfis

O Quadro 4 descreve os perfis de acesso e suas permissões. Na versão 1.0.0, os três perfis estão implementados: cada conta tem um perfil, escolhido no cadastro (Aluno ou Representante Escolar) ou concedido por um Administrador, e a API libera cada recurso só ao perfil correspondente (itens 13 a 15 da seção 4.4).

**Quadro 4 – Perfis de acesso**

| # | Nome do perfil | Características do perfil | Permissões de acesso |
| --- | --- | --- | --- |
| 1 | Administrador | Responsável por manter as contas, os perfis de acesso e as disciplinas da aplicação. O primeiro Administrador é criado na implantação, a partir de variáveis de ambiente; os demais recebem o perfil de outro Administrador | Listar as contas; mudar o perfil de uma conta, inclusive conceder o de Administrador; desativar, reativar e excluir contas, exceto a própria; criar e editar disciplinas, com o período letivo; escolher os Representantes de cada disciplina |
| 2 | Aluno | Estudante de EaD; usuário principal da plataforma, cria a própria conta (com a matrícula UnB opcional), consome conteúdo, acompanha prazos e registra anotações | Criar a própria conta; visualizar agenda e conteúdos das disciplinas em que está matriculado, incluindo as de exemplo, recebidas ao criar a conta; criar, editar e excluir as próprias anotações, dentro de cada matéria e na tela Anotações; visualizar seu painel de progresso |
| 3 | Representante Escolar | Preposto da instituição de ensino responsável por publicar informações acadêmicas; cria a própria conta escolhendo este perfil no cadastro, sem matrícula UnB | Nas disciplinas para as quais o Administrador o designou: publicar atividades e materiais, editar e excluir os que ele mesmo publicou, e matricular e remover os alunos da turma |

*Fonte: elaborado pelo grupo (2026)*

## 4.3 Cenários

O Quadro 5 lista os cenários funcionais e as sprints em que cada um é desenvolvido.

**Quadro 5 – Cenários funcionais**

| Numeração do cenário | Nome do cenário | Sprints |
| --- | --- | --- |
| CEN-00 | Acesso ao sistema (Login) | Sprint 6 e 7 |
| CEN-01 | Gestão e Visualização de Disciplinas (máximo 3 cliques) | Sprint 7 a 10 |
| CEN-02 | Navegação e Consulta de Atividades (tarefas e materiais) | Sprint 7 |
| CEN-03 | Acompanhamento na Agenda Unificada (Kanban) | Sprint 7 a 9 |
| CEN-04 | Controle e Progresso (marcar concluídas e atualizar barra) | Sprint 7 (adiantado da Sprint 8) |
| CEN-05 | Criação e Gestão de Anotações (cadernos digitais) | Sprint 10 |
| CEN-06 | Publicação de conteúdos pelo Representante Escolar | Sprint 10 |
| CEN-07 | Administração de contas, perfis e disciplinas | Sprint 10 |
| CEN-08 | Criação de conta, com escolha de perfil | Sprint 9 e 10 (a criação de disciplinas próprias, US13b, saiu do escopo) |

*Fonte: elaborado pelo grupo (2026)*

## 4.4 Tabela de Backlog do produto

O Product Backlog do projeto cAnCHA está organizado por ordem de prioridade. O progresso de cada disciplina é calculado como (entregas concluídas / total de entregas) x 100.

### 1. Acesso ao sistema (CEN-00 / REQ-08)

- **Tipo:** Funcional | **MoSCoW:** Must | **Sprint:** 6 e 7
- **História:** US08: Como aluno, quero entrar com e-mail e senha, para acessar somente os meus dados.
- **Critérios de Aceitação:** Dado um aluno cadastrado, quando informa e-mail e senha corretos, então entra e vê a tela Início. Dado uma senha errada, então vê “E-mail ou senha inválidos”. Dado um visitante sem login, quando abre qualquer tela, então é levado ao login. Dado um aluno logado, quando clicar em Sair, então volta ao login.
- **Teste:** CT-01

### 2. Disciplinas na tela Inicial (CEN-01 / REQ-01)

- **Tipo:** Funcional | **MoSCoW:** Must | **Sprint:** 6 e 7
- **História:** US01: Como aluno, quero ver minhas disciplinas na tela inicial, para acessá-las rapidamente.
- **Critérios de Aceitação:** Dado um aluno matriculado em 5 disciplinas, quando abre o Início, então vê 5 cards, um por disciplina. Dado um card, quando o aluno clica, então a disciplina abre. Dado um aluno sem matrícula, então vê uma mensagem de lista vazia. Dado que a API falha, então vê uma mensagem de erro com a opção de tentar de novo.
- **Teste:** CT-02, CT-08

### 3. Navegação rasa / 3 cliques (CEN-01 / REQ-02)

- **Tipo:** Não funcional | **MoSCoW:** Must | **Sprint:** 7 a 10
- **História:** US02: Como aluno com pouca familiaridade com tecnologia, quero chegar a qualquer disciplina, entrega ou material em até 3 cliques a partir do Início, para não me perder.
- **Critérios de Aceitação:** Dado qualquer tela, então o menu com ícone e texto está visível. Dado o Início, então qualquer disciplina abre em 1 clique e qualquer entrega ou material em até 3. Todo texto tem pelo menos 14px.
- **Teste:** CT-04

### 4. Entregas da disciplina (CEN-02 / REQ-03)

- **Tipo:** Funcional | **MoSCoW:** Must | **Sprint:** 7
- **História:** US03a: Como aluno, quero abrir uma disciplina e ver suas entregas com prazo e situação, para saber o que fazer primeiro.
- **Critérios de Aceitação:** Dado uma disciplina com entregas, quando o aluno a abre, então vê as entregas ordenadas por prazo, cada uma com título, tipo, prazo (dd/mm) e situação, e as atrasadas em destaque. Dado uma disciplina sem entregas, então vê uma mensagem de lista vazia. Dado uma disciplina em que o aluno não está matriculado, então o acesso é negado.
- **Teste:** CT-03

### 5. Materiais da disciplina (CEN-02 / REQ-09)

- **Tipo:** Funcional | **MoSCoW:** Must | **Sprint:** 7
- **História:** US03b: Como aluno, quero ver os materiais da disciplina na mesma página, para não procurar em outro sistema.
- **Critérios de Aceitação:** Dado uma disciplina com materiais, então cada um mostra título, tipo e data de publicação. Dado um material com link, quando o aluno clica, então ele abre em nova aba.
- **Teste:** CT-03

### 6. Próximas entregas no Início (CEN-03 / REQ-10)

- **Tipo:** Funcional | **MoSCoW:** Should | **Sprint:** 7
- **História:** US09: Como aluno, quero ver no Início as entregas que vencem primeiro, para saber o que fazer sem abrir a agenda.
- **Critérios de Aceitação:** Dado um aluno com entregas pendentes, quando abre o Início, então vê as 5 entregas não concluídas de prazo mais próximo, de todas as suas disciplinas, com título, disciplina e prazo. Dado um item, quando o aluno clica, então a disciplina dele abre.
- **Teste:** CT-05

### 7. Concluir entrega (CEN-04 / REQ-05)

- **Tipo:** Funcional | **MoSCoW:** Must | **Sprint:** 7 (adiantada da 8)
- **História:** US05a: Como aluno, quero marcar uma entrega como concluída, para registrar meu avanço.
- **Critérios de Aceitação:** Dado uma entrega a fazer, quando o aluno clica em Concluir, então ela passa a concluída só para ele, com a data registrada. Dado uma entrega concluída, quando o aluno desfaz, então ela volta a pendente. Dado uma entrega de disciplina em que não está matriculado, então a alteração é negada.
- **Teste:** CT-07, CT-10

### 8. Progresso por disciplina (CEN-04 / REQ-05)

- **Tipo:** Funcional | **MoSCoW:** Must | **Sprint:** 7 (adiantada da 8)
- **História:** US05b: Como aluno, quero ver uma barra de progresso por disciplina, para gerenciar meu tempo de estudo.
- **Critérios de Aceitação:** Dado uma disciplina com 4 entregas e 1 concluída, então a barra mostra 25%. Dado que o aluno conclui mais uma, então a barra passa a 50% sem recarregar a página. Dado uma disciplina sem entregas, então aparece "sem entregas" em vez de 0%.
- **Teste:** CT-07

### 9. Agenda Kanban (CEN-03 / REQ-04)

- **Tipo:** Funcional | **MoSCoW:** Must | **Sprint:** 7
- **História:** US04a: Como aluno, quero ver todas as entregas de todas as disciplinas em A fazer, Em andamento e Concluídas, para não perder prazos.
- **Critérios de Aceitação:** Dado entregas de 3 disciplinas, quando o aluno abre a Agenda, então todas aparecem nas três colunas, ordenadas por prazo, com título, disciplina, tipo e prazo. Dado um cartão, quando o aluno o move de coluna, então a situação muda pela mesma regra da US05a.
- **Teste:** CT-05

### 10. Filtro da agenda (CEN-03 / REQ-04)

- **Tipo:** Funcional | **MoSCoW:** Should | **Sprint:** 8 e 9 (não aceita na Review da Sprint 8; aceita em 19/11, na Planning da Sprint 9)
- **História:** US04b: Como aluno, quero filtrar a agenda por disciplina, para focar em uma matéria.
- **Critérios de Aceitação:** Dado o filtro "Filtrar por matéria" da Agenda, com todas as matérias marcadas de início, quando o aluno desmarca uma matéria, então as entregas dela somem em todas as vistas (Mês, Semana, Lista e Quadro); quando a marca de novo, elas voltam. Dado o filtro ativo no Quadro, quando o aluno move um cartão, arrastando ou pelo seletor "Mover para", então a situação muda e é salva.
- **Teste:** CT-05

### 11. Anotações (CEN-05 / REQ-06)

- **Tipo:** Funcional | **MoSCoW:** Could | **Sprint:** 10
- **História:** US06a: Como aluno, quero criar anotações dentro de uma disciplina, para centralizar meus estudos. US06b: Como aluno, quero editar e excluir minhas anotações, para manter o caderno organizado.
- **Critérios de Aceitação:** US06a: Dado uma disciplina em que o aluno está matriculado, quando ele cria uma anotação com título (até 120 caracteres) e texto, então ela aparece na lista da disciplina com a data. As anotações aparecem de duas formas: dentro da página de cada matéria, só para leitura, e na tela Anotações, que reúne as matérias do aluno, com busca. Outro aluno nunca vê a anotação. US06b: Dado uma anotação, quando o aluno a edita, então o novo texto é salvo e aparece nas duas formas de consulta; quando a exclui, o sistema pede confirmação e ela some. Ninguém edita nem exclui a anotação de outro aluno.
- **Teste:** CT-06

### 12. Dados sempre vindos da API (Todos / REQ-07)

- **Tipo:** Não funcional | **MoSCoW:** Must | **Sprint:** 7 a 10
- **História:** (Requisito técnico, verificado dentro de cada história.)
- **Critérios de Aceitação:** Toda tela obtém os dados da API REST ao carregar e reflete uma alteração feita pelo aluno sem recarregar a página.
- **Teste:** CT-08

### 13. Criação de conta (CEN-08 / REQ-14)

- **Tipo:** Funcional | **MoSCoW:** Should | **Sprint:** 9, com a escolha de perfil na 10
- **História:** US13a: Como aluno, quero criar a minha conta, para usar o cAnCHA sem depender de uma conta de teste.
- **Critérios de Aceitação:** US13a: Dado o formulário com nome, e-mail, senha e confirmação válidos, quando o aluno envia, então a conta é criada e o Login mostra "Conta criada!". A matrícula UnB é opcional; se preenchida, tem 9 dígitos e não pode ser de outra conta. Dado um e-mail ou uma matrícula já cadastrados, então a conta não é criada e a tela avisa. A senha tem no mínimo 8 caracteres e é igual à confirmação, e o backend repete essas validações. Dada uma conta recém-criada, quando o aluno entra pela primeira vez, então já está matriculado nas disciplinas de exemplo, com progresso 0%, e não vê nada de outro aluno. No cadastro, a pessoa escolhe o perfil Aluno ou Representante Escolar: a matrícula UnB só vale para o Aluno, só o Aluno recebe as disciplinas de exemplo, e o perfil Administrador não pode ser escolhido.
- **Teste:** CT-11

### 14. Publicação pelo Representante Escolar (CEN-06 / REQ-11)

- **Tipo:** Funcional | **MoSCoW:** Could | **Sprint:** 10 (fora da versão até a v1.6)
- **História:** US11: Como representante escolar, quero publicar, editar e remover as atividades e os materiais das turmas sob minha responsabilidade e matricular os alunos nelas, para manter as disciplinas atualizadas.
- **Critérios de Aceitação:** Dado um Representante, quando entra, então vê só as disciplinas para as quais o Administrador o designou, sem as telas do Aluno. Dada uma dessas disciplinas, quando publica uma atividade (título, tipo e prazo) ou um material (título, tipo e link), então os alunos matriculados o veem, e o conteúdo guarda quem o publicou. Ele edita e exclui, com confirmação, só o que ele mesmo publicou; o conteúdo de outra pessoa e as turmas de outro Representante são recusados (HTTP 403). Ele matricula e remove os alunos da turma.
- **Teste:** CT-13

### 15. Administração de contas e disciplinas (CEN-07 / REQ-12)

- **Tipo:** Funcional | **MoSCoW:** Could | **Sprint:** 10 (fora da versão até a v1.6)
- **História:** US12: Como administrador, quero gerenciar as contas, os perfis e as disciplinas, para manter o sistema.
- **Critérios de Aceitação:** Dado um Administrador, quando entra, então vê as telas Contas e Disciplinas, fechadas aos outros perfis (HTTP 403). Ele muda o perfil das contas, inclusive concedendo o de Administrador, e desativa, reativa e exclui contas, com confirmação, mas não mexe na própria conta. Conta desativada não entra. Ele cria e edita disciplinas com nome e período letivo, sem repetir nome e período, e escolhe os Representantes de cada uma.
- **Teste:** CT-14

### Fora desta versão (Won't)

- **Criação de disciplinas próprias (CEN-08 / REQ-14):** US13b: Como aluno, quero criar as minhas próprias disciplinas, para organizar no cAnCHA as matérias que eu curso de verdade. Retirada do escopo por decisão do PO em 30/11/2026: com os perfis da Sprint 10, as disciplinas passaram a ser criadas pelo Administrador (US12). O CT-12 continua escrito na seção 6.2, para o caso de a história ser retomada.

Até a v1.6, as histórias US11 (Representante Escolar) e US12 (Administrador) estavam nesta lista; elas saíram dela na Planning da Sprint 10 e estão nos itens 14 e 15.

---

# 5 MÉTRICAS E MEDIÇÕES

## 5.1 GQM de medições

Para o acompanhamento do projeto cAnCHA, a equipe adotará o método GQM (*Goal-Question-Metric*), relacionando os objetivos de medição às questões que precisam ser respondidas e às métricas utilizadas para respondê-las. A definição das métricas está relacionada às características do projeto estabelecidas nas seções anteriores. Como o desenvolvimento utiliza Scrum com sprints semanais e práticas técnicas de Extreme Programming (XP), serão acompanhados indicadores relacionados ao cumprimento das entregas, à qualidade do código e aos defeitos identificados durante o desenvolvimento. Além disso, considerando que um dos principais objetivos do cAnCHA é reduzir a quantidade de cliques necessários para que o estudante encontre suas atividades, serão realizadas medições relacionadas à usabilidade da aplicação.

- **O1. Acompanhar o progresso do desenvolvimento**
  - **Questão:** A sprint entregou o que foi planejado?
    - **Métrica M1 (Histórias concluídas):** (Histórias aceitas pelo PO ÷ histórias planejadas) x 100. Valor esperado: ≥ 80%. Coleta: Scrum Master, na Review. Interpretação: Abaixo de 80%, discutir na Retrospectiva e aplicar o critério 3 da seção 2.6.
    - **Métrica M2 (Tarefas concluídas):** (Tarefas da sprint fechadas até a Review ÷ tarefas da sprint) x 100, contando as issues com a label `tarefa` na milestone. Valor esperado: ≥ 80%. Coleta: Scrum Master, na Review, pelo filtro de issues da milestone. Interpretação: Abaixo de 80%, discutir na Retrospectiva; se a causa for a semana de provas, aplicar o critério 1 da seção 2.6.
- **O2. Avaliar a qualidade técnica do software**
  - **Questão:** Quantos defeitos aparecem?
    - **Métrica M3 (Defeitos por sprint):** Issues com a label `bug` abertas na sprint. Valor esperado: queda a partir da Sprint 9. Coleta: Analista de Qualidade, pelo filtro de issues do GitHub. Interpretação: Aumento de defeitos exige ação na Retrospectiva.
  - **Questão:** Os testes passam?
    - **Métrica M4 (Aprovação dos testes):** (Execuções da CI nos pull requests para a `developer` sem falha ÷ total de execuções) x 100. Valor esperado: nenhum pull request integrado com a CI falhando; a taxa mostra com que frequência o código chega ao pull request sem passar nos testes. Coleta: Analista de Qualidade, na aba Actions. Interpretação: Falha num pull request é corrigida antes do merge; taxa em queda entre sprints é discutida na Retrospectiva.
  - **Questão:** Os defeitos são corrigidos a tempo?
    - **Métrica M5 (Correção de defeitos):** (Defeitos que impedem critérios, corrigidos ÷ identificados) x 100. Valor esperado: 100% antes da Review. Coleta: Analista de Qualidade. Interpretação: Defeito aberto impede o aceite da história.
- **O3. Avaliar a profundidade de navegação**
  - **Questão:** O aluno chega à disciplina em até 3 cliques?
    - **Métrica M6 (Cliques até a disciplina):** Cliques desde o Início até a página da disciplina abrir. Valor esperado: ≤ 3 para todos os participantes da rodada. Coleta: Observador, nas rodadas de usabilidade, a partir da Sprint 9. Interpretação: Acima de 3, registrar o caminho feito e abrir um item no backlog.
    - **Métrica M7 (Cliques até a entrega):** Cliques desde o Início até ver a entrega pedida. Valor esperado: ≤ 3 para todos os participantes da rodada. Coleta: Observador. Interpretação: Idem M6.
  - **Questão:** O aluno completa as tarefas sozinho?
    - **Métrica M8 (Taxa de sucesso):** (Tarefas concluídas sem ajuda, em até 2 minutos ÷ tarefas propostas) x 100. Valor esperado: ≥ 80%. Coleta: Observador. Interpretação: Tarefa abaixo de 80% vira item do backlog.
- **O4. Avaliar a centralização dos prazos**
  - **Questão:** O aluno identifica o próximo prazo de uma tela só?
    - **Métrica M9 (Tempo até o próximo prazo):** Segundos desde o Início até o participante dizer qual é a próxima entrega. Valor esperado: ≤ 30 segundos para cada participante. Coleta: Observador com cronômetro. Interpretação: Acima de 30s, rever a tela Início.
- **O5. Avaliar a compreensão do progresso**
  - **Questão:** O aluno entende quanto já concluiu?
    - **Métrica M10 (Acerto na leitura do progresso):** (Participantes cuja resposta difere no máximo 10 pontos do valor real ÷ participantes) × 100. Valor esperado: ≥ 80%. Coleta: Observador. Interpretação: Abaixo de 80%, rever o painel de progresso.
  - **Questão:** O aluno ficou satisfeito?
    - **Métrica M11 (Nota SUS):** Questionário SUS de 10 itens. Valor esperado: média ≥ 68, calculada sobre as sessões acumuladas das rodadas. Coleta: Analista de Qualidade, ao fim de cada sessão. Interpretação: Abaixo de 68, as respostas abertas viram itens do backlog.
- **O6. Corrigir os problemas de uso entre as rodadas**
  - **Questão:** Os problemas encontrados numa rodada são corrigidos antes da seguinte?
    - **Métrica M12 (Problemas de usabilidade):** Problemas encontrados por rodada, classificados por gravidade (grave: impede concluir a tarefa; moderado: atrasa a tarefa ou exige ajuda; leve: incomoda sem atrasar). Valor esperado: todos os graves corrigidos antes do congelamento do código. Coleta: Observador, que registra cada problema como issue no GitHub. Interpretação: Problema grave vira prioridade da próxima Planning. Com o cancelamento da rodada 2, a métrica tem um único ponto de coleta, o da rodada 1.

**Procedimento dos testes de usabilidade:** Os testes de usabilidade foram planejados em rodadas pequenas com estudantes de EaD, uma por sprint a partir da Sprint 9, com participantes usando o ambiente publicado em sessões de até 20 minutos. Foi realizada uma única rodada: a rodada 1, na Sprint 9, com três estudantes, depois de a criação de conta (US13a) estar publicada — cada participante começou criando a própria conta, que já recebe as disciplinas de exemplo. Cada participante executou cinco tarefas: T1, abrir uma disciplina indicada; T2, achar uma entrega e dizer o prazo; T3, dizer qual é a próxima entrega; T4, dizer a porcentagem concluída de uma matéria; T5, marcar uma entrega como concluída. Um observador registrou cliques, tempo, sucesso e respostas numa planilha, sem ajudar, e ao fim o participante respondeu ao SUS. O serviço publicado foi acordado 5 minutos antes de cada sessão (risco R7). A rodada 2, prevista para a Sprint 10, foi cancelada (#204), e os resultados da rodada 1 estão registrados em [resultados da rodada 1 de usabilidade](metricas/rodada-1-usabilidade.md).

Pela curva de Nielsen (2000), um participante encontra em média 31% dos problemas de uso, e dois encontram cerca de metade. O autor recomenda várias rodadas pequenas, com correções entre elas, e pelo menos três pessoas por perfil para cobrir a variedade de comportamentos. O grupo planejou uma rodada por sprint com essa justificativa, mas realizou apenas a rodada 1: com três participantes, ela alcança o mínimo de três pessoas por perfil que o autor recomenda, embora não cumpra a recomendação de repetir a avaliação depois das correções. Essa limitação está registrada no resultado da rodada.

Os valores coletados a cada sprint ficam registrados na pasta de métricas da documentação, começando pelo [registro das Sprints 6 e 7](metricas/relatorio-sprints-6-e-7.md). O registro da Sprint 9 reúne as doze métricas, de M1 a M12, porque foi a sprint da rodada 1 de usabilidade ([registro da Sprint 9](metricas/metricas-m1-m5-sprint-9.md)).

---

# 6 TESTES DE SOFTWARE

## 6.1 Estratégia de testes

A estratégia de testes do cAnCHA será baseada nos níveis de teste unitário, integração e sistema, complementados por testes funcionais e não funcionais. Alinhada ao processo de desenvolvimento, a estratégia preconiza:

- **Ferramentas por nível:** Testes unitários usam JUnit 5 e Mockito no back-end, e Vitest e Testing Library no front-end. Testes de integração usam Spring Boot Test com banco H2 e Flyway. Testes de sistema são executados manualmente pelo roteiro da seção 6.2 no ambiente publicado (Render/Neon).
- **Metas não funcionais:** Desempenho (REQ-13): 95% das consultas em até 2 segundos, medidas com o serviço já ativo. Cobertura: pelo menos 80% no back-end e 70% no front-end, medidas com JaCoCo e Vitest.
- **Registro de defeitos:** Todo teste recusado gera uma issue com a label `bug`, ligada ao caso de teste e à história afetada.
- **Calendário de execução:** Sprint 7: CT-01 a CT-05, CT-07 e CT-08, registrados no [relatório de testes da Sprint 7](testes/relatorio-sprint-7.md). Sprint 8: reexecução de CT-03, CT-04, CT-05 e CT-07 na versão publicada, feita na Review de 18/11 ([ata 9](atas-reuniao/ata-reuniao-9.md)). Sprint 9: CT-05 com o filtro da Agenda (US04b), CT-11 com a criação de conta (US13a) e rodada 1 dos testes de usabilidade, com 3 estudantes. Sprint 10: execução completa de CT-01 a CT-14, com o CT-06 e o CT-11 atualizados e os novos CT-12 (US13b), CT-13 (US11) e CT-14 (US12); sem rodada de usabilidade, por cancelamento da rodada 2. O CT-09 roda em toda integração contínua.

## 6.2 Roteiro de teste

Os casos usam a carga de teste do banco (`aluno1@cancha.test` e `aluno2@cancha.test`, senha descrita no README, matriculados nas 5 disciplinas da carga inicial). Como os prazos da carga são calculados a partir da data do dia e o número de entregas muda com a carga, os resultados esperados descrevem critérios verificáveis (ordem, cálculo, permissões), e não valores fixos.

### CT-01. Autenticação do usuário

- **Objetivo:** Verificar entrada com credenciais válidas, recusa de inválidas, saída e proteção das telas.
- **Pré-condições:** aluno1 cadastrado; ninguém logado.
- **Dados de entrada:** E-mail `aluno1@cancha.test`; senha correta; senha errada qualquer.
- **Passos:** 1. Abrir a tela de login. 2. Entrar com a senha errada. 3. Entrar com a senha correta. 4. Clicar em Sair. 5. Abrir o endereço do Início sem login.
- **Resultado esperado:** 2: mensagem "E-mail ou senha inválidos" e continua no login. 3: abre o Início. 4: volta ao login. 5: é levado ao login.

### CT-02. Acesso às disciplinas

- **Objetivo:** Verificar que o aluno vê só as suas disciplinas e abre cada uma.
- **Pré-condições:** Logado como aluno1.
- **Passos:** 1. Observar o Início. 2. Clicar no card de Química.
- **Resultado esperado:** 1: 5 cards (Matemática, Português, História, Física e Química, pela carga renomeada na migration V13). 2: abre a página da disciplina escolhida.

### CT-03. Localização de entrega e material

- **Objetivo:** Verificar a lista de entregas e de materiais da disciplina.
- **Pré-condições:** Logado como aluno1; carga de entregas e materiais.
- **Dados de entrada:** A primeira entrega pendente de Química; o primeiro material de Química.
- **Passos:** 1. Abrir Química. 2. Localizar a primeira entrega pendente. 3. Abrir o primeiro material.
- **Resultado esperado:** 1: entregas ordenadas por prazo, cada uma com título, tipo, prazo (dd/mm) e situação; as atrasadas em destaque. 2: o prazo mostrado é o mesmo da Agenda. 3: o material abre em nova aba.

### CT-04. Limite de navegação

- **Objetivo:** Contar os cliques do Início até uma disciplina, uma entrega e um material.
- **Pré-condições:** Logado como aluno1, no Início.
- **Dados de entrada:** Alvos: Química, a primeira entrega pendente de Química e o primeiro material de Química.
- **Passos:** Para cada alvo, partir do Início e contar os cliques até ele aparecer.
- **Resultado esperado:** No máximo 3 cliques para cada alvo.

### CT-05. Agenda e próximas entregas

- **Objetivo:** Verificar a centralização e a ordem dos prazos e o filtro por matéria em todas as vistas da Agenda.
- **Pré-condições:** Logado como aluno1; carga com entregas em situações diferentes, em mais de uma disciplina.
- **Dados de entrada:** Uma matéria do filtro e, depois, duas matérias ao mesmo tempo.
- **Passos:** 1. Ler as próximas entregas no Início. 2. Abrir a Agenda. 3. Em cada vista da Agenda, desmarcar uma matéria no filtro. 4. Ainda em cada vista, deixar só duas matérias marcadas. 5. Com o filtro ativo, mover um cartão de coluna. 6. Limpar o filtro.
- **Resultado esperado:** 1: as 5 entregas não concluídas de prazo mais próximo, de todas as disciplinas, em ordem de prazo. 2: todas as entregas do aluno, cada uma na coluna da sua situação, em ordem de prazo; o total de cartões é igual ao total de entregas. 3: a matéria desmarcada deixa de aparecer, e o filtro vale igual em todas as vistas da Agenda. 4: só as entregas das duas matérias marcadas aparecem, mantida a ordem por prazo. 5: o cartão muda de coluna e a situação é gravada, sem o filtro ser perdido. 6: todas as entregas voltam a aparecer.

### CT-06. Registro de anotação

- **Objetivo:** Verificar criar, editar e excluir anotação, as duas formas de consultá-las e a privacidade.
- **Pré-condições:** Logado como aluno1, matriculado em mais de uma disciplina.
- **Dados de entrada:** Título "Resumo GQM"; texto "Objetivo, questão, métrica"; novo texto "Objetivo, questão e métrica"; uma segunda anotação em outra disciplina.
- **Passos:** 1. Criar a anotação em Química. 2. Editá-la. 3. Criar uma segunda anotação em outra disciplina. 4. Abrir as anotações dentro de Química. 5. Abrir a tela com as anotações de todas as matérias. 6. Entrar como aluno2 e abrir Química. 7. Voltar como aluno1 e excluir a anotação de Química.
- **Resultado esperado:** 1: aparece na lista com a data. 2: o novo texto fica salvo. 4: dentro da matéria aparecem só as anotações dela. 5: a tela geral mostra as anotações das duas disciplinas, cada uma identificada pela matéria a que pertence. 6: aluno2 não vê nenhuma anotação do aluno1. 7: o sistema pede confirmação e a remove, e ela some das duas formas de consulta.

### CT-07. Painel de progresso

- **Objetivo:** Verificar o cálculo e a atualização do progresso.
- **Pré-condições:** Logado como aluno1; Química com pelo menos uma entrega pendente.
- **Dados de entrada:** Uma entrega pendente de Química.
- **Passos:** 1. Anotar o total de entregas e as concluídas de Química e ler o progresso. 2. Concluir a entrega. 3. Ler de novo. 4. Ler o progresso do semestre.
- **Resultado esperado:** 1: progresso = concluídas ÷ total × 100. 3: o valor passa a (concluídas + 1) ÷ total × 100, sem recarregar a página. 4: entregas concluídas no semestre ÷ entregas do semestre × 100.

### CT-08. Integração front-end e API

- **Objetivo:** Verificar que as telas mostram os dados devolvidos pela API.
- **Pré-condições:** Ambiente publicado ativo; logado como aluno1.
- **Passos:** 1. Abrir o Início com a aba Rede do navegador aberta. 2. Concluir uma entrega.
- **Resultado esperado:** 1: a chamada `GET /disciplinas` responde 200 com 5 itens, e a tela mostra os mesmos 5. 2: a chamada de alteração responde 200, e a tela muda sem recarregar.

### CT-09. Regras e componentes isolados

- **Objetivo:** Verificar regras e componentes por testes automatizados.
- **Pré-condições:** Testes automatizados configurados.
- **Dados de entrada:** Casos dos testes: progresso com 0, 1 e 4 entregas concluídas de 4; lista de entregas fora de ordem.
- **Passos:** Rodar `./mvnw test` no back-end e `npm test` no front-end, ou abrir o resultado da CI.
- **Resultado esperado:** Todos passam; o cálculo devolve 0%, 25% e 100%; a lista sai ordenada por prazo.

### CT-10. Fluxo completo do aluno

- **Objetivo:** Verificar o fluxo login, disciplina, entrega, conclusão e progresso.
- **Pré-condições:** Ambiente publicado; carga de teste; ninguém logado.
- **Dados de entrada:** Credenciais do aluno1.
- **Passos:** 1. Entrar. 2. Abrir Química. 3. Abrir a primeira entrega pendente e ler o prazo. 4. Concluir. 5. Voltar ao Início.
- **Resultado esperado:** Fluxo sem erros; o prazo confere com a lista da disciplina; o progresso de Química e o do semestre aumentam com a entrega concluída, pela regra do CT-07; cada tela-alvo em até 3 cliques.

### CT-11. Criação de conta, com escolha de perfil

- **Objetivo:** Verificar o cadastro com escolha de perfil, com e sem matrícula UnB, a recusa de dados já cadastrados e do perfil Administrador, a validação da confirmação de senha no back-end e o estado inicial de cada conta nova.
- **Pré-condições:** Ambiente publicado; ninguém logado; um e-mail ainda sem conta e outro já cadastrado.
- **Dados de entrada:** Nome, e-mail novo, senha de no mínimo 8 caracteres e a confirmação igual; uma matrícula UnB de 9 dígitos ainda não usada; um e-mail já cadastrado; uma requisição `POST /auth/cadastro` com o perfil Administrador.
- **Passos:** 1. Abrir o Cadastro, escolher o perfil Aluno e criar uma conta com matrícula UnB preenchida. 2. Criar outra conta como Aluno, com a matrícula em branco. 3. Escolher o perfil Representante Escolar e observar o campo de matrícula UnB; criar a conta. 4. Tentar criar uma conta com um e-mail já cadastrado. 5. Tentar criar uma conta com a matrícula UnB de outra conta. 6. Enviar o formulário com a senha menor que 8 caracteres e, depois, com a confirmação diferente da senha. 7. Enviar `POST /auth/cadastro` com o perfil Administrador, por fora da tela. 8. Entrar com uma das contas de Aluno criadas e abrir o Início. 9. Entrar com a conta de Representante criada e abrir Matérias.
- **Resultado esperado:** 1 e 2: a conta é criada e o Login mostra "Conta criada!"; a matrícula em branco não impede o cadastro. 3: o campo de matrícula UnB não é exibido para o Representante Escolar, e a conta é criada; enviada por fora da tela, a matrícula com o perfil Representante é recusada com HTTP 400. 4: a conta não é criada e a tela avisa que o e-mail já está cadastrado. 5: a conta não é criada e a tela avisa que a matrícula já está em uso. 6: a tela recusa o envio nos dois casos; chamado direto, o back-end responde HTTP 400 também na confirmação diferente (defeito D3 do [relatório da Sprint 9](testes/relatorio-sprint-9.md), corrigido na própria Sprint 9). 7: a resposta é HTTP 400 e nenhuma conta de Administrador é criada. 8: o aluno já está matriculado nas 5 disciplinas de exemplo, cada uma com progresso 0% e nenhuma entrega concluída, e não vê dados de outro aluno. 9: o Representante não está matriculado nas disciplinas de exemplo e é levado às telas do seu perfil, não às do Aluno.

### CT-12. Criação de disciplina própria

- **Objetivo:** Verificar a criação de disciplinas próprias pelo aluno, a obrigatoriedade dos campos, a recusa de repetição, o isolamento entre contas e a convivência com as disciplinas de exemplo (US13b).
- **Situação:** Não executável na Sprint 10. A US13b não foi implementada: o `POST /disciplinas` não existe, e a criação de disciplinas ficou restrita ao Administrador (CT-14). O caso fica escrito para o caso de a história ser retomada.
- **Pré-condições:** Ambiente publicado; logado como aluno1; uma segunda conta (aluno2) disponível.
- **Dados de entrada:** Nome "Cálculo 1" e período letivo "2026.2".
- **Passos:** 1. Em Matérias, abrir "Nova disciplina" e salvar com os campos em branco. 2. Informar nome e período e salvar. 3. Abrir a página da disciplina criada. 4. Abrir o Início. 5. Tentar criar de novo a mesma disciplina, com o mesmo nome e período. 6. Entrar como aluno2 e abrir Matérias. 7. Criar, como aluno2, uma disciplina com o mesmo nome e período da do aluno1.
- **Resultado esperado:** 1: a tela recusa o envio e indica que nome e período são obrigatórios. 2: a disciplina é criada, o aluno fica matriculado nela e ela aparece em Matérias com progresso 0%. 3: a página mostra o estado vazio, sem entregas e sem materiais. 4: a disciplina aparece no Início com 0%, e as 5 disciplinas de exemplo continuam na conta. 5: a disciplina não é criada e a tela avisa que já existe uma disciplina com esse nome e período (HTTP 409). 6: o aluno2 não vê a disciplina do aluno1, apenas as de exemplo. 7: a criação é aceita, porque a unicidade vale por aluno.

### CT-13. Publicação de conteúdo pelo Representante Escolar

- **Objetivo:** Verificar que o Representante Escolar publica, edita e exclui atividades e materiais nas disciplinas sob sua responsabilidade, matricula alunos na turma, e que não alcança disciplinas de outro Representante nem recursos do Aluno (US11).
- **Pré-condições:** Ambiente publicado; duas contas de Representante Escolar (rep1 e rep2), cada uma designada pelo Administrador para disciplinas diferentes (vínculo `disciplina_representante`, migration V11); uma conta de aluno (aluno1).
- **Dados de entrada:** Atividade "Lista de exercícios 1", com prazo futuro; material "Slides da aula 1", com link; alterações de título e de prazo; o aluno1 para matricular.
- **Passos:** 1. Entrar como rep1 e abrir a lista das disciplinas sob sua responsabilidade. 2. Abrir uma delas e publicar a atividade. 3. Publicar o material na mesma disciplina. 4. Editar o título e o prazo da atividade e, depois, excluir o material. 5. Abrir os alunos da turma, matricular o aluno1 e, em seguida, removê-lo. 6. Entrar como aluno1, abrir a disciplina e conferir a atividade publicada. 7. Como rep2, tentar abrir e publicar numa disciplina do rep1, pela API. 8. Como aluno1, tentar as operações de publicação pela API. 9. Conferir, em cada perfil, quais telas o menu oferece.
- **Resultado esperado:** 1: a lista traz só as disciplinas designadas ao rep1. 2 e 3: a atividade e o material são criados e aparecem na página da disciplina, com o autor registrado. 4: a edição é salva e o material deixa de aparecer. 5: o aluno passa a constar na turma e, depois, deixa de constar. 6: o aluno vê a atividade publicada, com prazo e situação, e não vê ações de publicação. 7: as operações são recusadas com HTTP 403, e o conteúdo do rep1 continua intacto. 8: todas as operações são recusadas com HTTP 403, pela restrição de papel do controlador. 9: cada perfil só alcança as telas correspondentes às suas permissões, pelas rotas por papel.

### CT-14. Administração de contas e disciplinas

- **Objetivo:** Verificar que o Administrador lista contas, altera perfis, concede o perfil de Administrador, desativa e exclui contas, e cria e edita disciplinas, e que esses recursos ficam fechados aos outros perfis (US12).
- **Pré-condições:** Ambiente publicado; uma conta de Administrador; uma conta de aluno (aluno1), uma de Representante (rep1) e uma conta descartável criada para ser excluída.
- **Dados de entrada:** Nome "Banco de Dados" e período "2026.2" para a disciplina nova; nome corrigido "Bancos de Dados" e período "2027.1" para a edição.
- **Passos:** 1. Entrar como Administrador e abrir a tela de gerenciamento de contas. 2. Alterar o perfil do aluno1 para Representante Escolar. 3. Conceder o perfil de Administrador a outra conta e entrar com ela. 4. Desativar a conta do rep1 e tentar entrar com ela. 5. Excluir a conta descartável. 6. Criar a disciplina nova e, em seguida, editar o nome e o período dela. 7. Designar um Representante para a disciplina criada. 8. Entrar como aluno1 e como rep1 e procurar o menu de administração; tentar as mesmas operações pela API.
- **Resultado esperado:** 1: a lista mostra as contas com nome, e-mail, perfil e situação. 2: o perfil é alterado e passa a valer no próximo acesso da conta. 3: a conta promovida alcança a tela de administração. 4: o login da conta desativada é recusado. 5: o sistema pede confirmação antes de excluir e, confirmado, a conta deixa de aparecer na lista. 6: a disciplina é criada e a edição de nome e período é salva. 7: o Representante designado passa a ver a disciplina na sua lista, pelo vínculo da V11. 8: o menu de administração não aparece para Aluno nem para Representante Escolar, e as operações pela API são recusadas com HTTP 403.

---

# REFERÊNCIAS

AMBIENTES virtuais de aprendizagem na educação à distância: propostas de interface. ***Educere et Educare***: Revista de Educação, Cascavel, 2025. Disponível em: <https://e-revista.unioeste.br/index.php/educereeteducare/en/article/view/28180>. Acesso em: 29 set. 2026.

COGNITIVE load and pedagogical tension in multi-platform online learning: evidence from Chinese higher education. ***PLOS One***, 2026. Disponível em: <https://journals.plos.org/plosone/article?id=10.1371%2Fjournal.pone.0347566>. Acesso em: 29 set. 2026.

FEITOSA, Murilo Carvalho; MOURA, Patrícia de Souza; RAMOS, Maria do Socorro Ferreira; LAVOR, Otávio Paulino. **Ensino remoto: o que pensam os alunos e professores?** In: CONGRESSO SOBRE TECNOLOGIAS NA EDUCAÇÃO (CTRL+E), 5., 2020, Evento Online. *Anais* [...]. Porto Alegre: Sociedade Brasileira de Computação, 2020. p. 60-68. DOI: <https://doi.org/10.5753/ctrle.2020.11383>.

INEP. **Inep divulga resultado do Censo Superior 2024**. Brasília: Inep, 22 set. 2025. Disponível em: <https://www.gov.br/inep/pt-br/centrais-de-conteudo/noticias/censo-da-educacao-superior/inep-divulga-resultado-do-censo-superior-2024>. Acesso em: 29 set. 2026.

NIELSEN, Jakob. **Why you only need to test with 5 users**. Nielsen Norman Group, 18 mar. 2000. Disponível em: <https://www.nngroup.com/articles/why-you-only-need-to-test-with-5-users/>. Acesso em: 16 nov. 2026.

ZAPHIRIS, P.; KURNIAWAN, S. H.; ELLIS, R. D. **Age differences and the depth-breadth tradeoff in hierarchical online information systems**. [S. l.], 2003. Disponível em: <https://ktisis.cut.ac.cy/server/api/core/bitstreams/e7f2092f-b90e-41b4-b946-d853b5f1c53d/content>. Acesso em: 29 set. 2026.
