
# Ata da 11ª reunião da disciplina "Métodos de Desenvolvimento de Software"

[//]: # (**Ordem do escrivão da ata:** Ana Jullia Barbara Mendes Lopes, Eduardo Viana Ribeiro da Silva, Gustavo Linhares Lima, Jefferson de Souza Reis, João Lucas R. Cabral, Pedro Henrique Galdino de Andrade Wollmann, Pedro Lucas Souza Silva, Thiago Kauã de Sousa Cardoso.)

**Data**: 25/11/2026 **Local**: Teams <br>
**Projeto**: cAnCHA <br>
**Assunto**: Sprint Review da Sprint 9 e rodada 1 de testes de usabilidade <br>
**Escrivão**: Ana Jullia Barbara Mendes Lopes

<center>

**Tabela 01** - Previsão de início e término da reunião

|   | Horário Previsto | Horário Realizado |
| :-: | :-: | :-: |
| **Início da reunião** | 20:00 | 20:00 |
| **Fim da reunião** | — | 21:22 |

*Fonte: elaborado pelo grupo (2026)*

</center>

## 1. Identificação

<center>

**Tabela 02** - Integrantes presentes

| Convidados | Presente |
| --- | :-: |
| Ana Jullia Barbara Mendes Lopes | — |
| Eduardo Viana Ribeiro da Silva | X |
| Gustavo Linhares Lima | X |
| Jefferson de Souza Reis | X |
| João Lucas R. Cabral | X |
| Pedro Henrique Galdino de Andrade Wollmann | — |
| Pedro Lucas Souza Silva | X |
| Thiago Kauã de Sousa Cardoso | X |

*Fonte: elaborado pelo grupo (2026)*

</center>

**Legenda:** X = presente; — = ausente. O horário de término não foi definido previamente.

**Nota:** esta ata foi escrita em 29/11/2026, a partir da transcrição da reunião e da distribuição de tarefas da Sprint 10.

## 2. Pautas

A Sprint 9 ocorreu de 19/11 a 25/11, com foco na criação de conta, na validação do aplicativo com estudantes e na correção dos defeitos encontrados durante a inspeção de código. A Review foi abordada na parte final da reunião de usabilidade, com a discussão dos resultados das sessões e das pendências para a última sprint. Os resultados abaixo incluem os registros consolidados após a reunião.

<center>

**Tabela 03** - Pautas discutidas na reunião e resultados da sprint

| **N°** | **Descrição** |
| --- | --- |
| 1 | **Situação de partida.** A US04b (filtro da Agenda por disciplina), que não havia sido aceita na Review da Sprint 8, foi aceita na Planning da Sprint 9, em 19/11, após o ajuste do critério de aceitação ao protótipo. A US13a (criação de conta) entrou como história principal da Sprint 9, e a US13b (criação de disciplinas próprias) ficou condicionada à capacidade da equipe, conforme a Tabela 1 do Documento de Visão v1.6. |
| 2 | **Rodada 1 de usabilidade.** Foram realizadas sessões com três estudantes no ambiente publicado (v0.1.1). Cada participante criou a própria conta e executou as tarefas previstas no procedimento de usabilidade da seção 5.1 da Visão. Ao final, os participantes responderam ao formulário SUS. A divisão da Agenda por dias e meses e a identificação das disciplinas por cores receberam avaliações positivas. Um dos participantes acessou a disciplina diretamente pela tela Início, com apenas um clique. |
| 3 | **Resultados da usabilidade.** A rodada obteve SUS médio de 81,67, acima da meta de 68. Os 18 registros de tarefas foram marcados como concluídos. Foram encontrados quatro problemas de usabilidade, sendo dois moderados e dois leves, sem problemas graves. A M7 não foi coletada, e a M9 ficou abaixo da meta estabelecida, conforme o relatório da rodada 1. |
| 4 | **Criação de conta.** A equipe discutiu a pouca visibilidade da opção de cadastro na tela de Login. Foi sugerida uma tela inicial com as opções de entrar ou criar conta. A observação reforçou a necessidade de melhorar o fluxo de cadastro, já contemplado na #195 e no PR #196. Também foram identificadas melhorias na visualização da senha e na apresentação do nome informado no cadastro. |
| 5 | **Testes de aceitação.** O relatório da Sprint 9, consolidado em 26/11, registrou a aprovação do CT-05, que verifica o filtro por disciplina nas vistas da Agenda. O CT-11 teve cinco dos seis passos aprovados, com falha na validação da confirmação de senha pelo backend (defeito D3). A correção foi integrada em 26/11 pelo PR #198, completando o critério 4 da US13a. O registro do aceite da história deve considerar essa correção. |
| 6 | **Materiais das disciplinas.** Foi discutida a utilização de exemplos mais simples nos testes, considerando que os participantes não estavam familiarizados com as disciplinas da carga inicial. Também foi levantada a possibilidade de disponibilizar outros tipos de materiais, como vídeos e arquivos PDF, relacionada à implementação dos novos perfis de usuário. |
| 7 | **Anotações.** A funcionalidade não estava disponível por completo durante os testes de usabilidade. A integração do frontend dependia da conclusão do backend (#137). A equipe discutiu a necessidade de priorizar essa entrega para concluir a US06 na última sprint. |
| 8 | **Perfis e escopo restante.** Foram discutidas a implementação dos novos perfis e a capacidade da equipe para concluir as funcionalidades restantes. O planejamento posterior da Sprint 10 passou a contemplar as anotações (US06a e US06b), a criação de disciplinas próprias (US13b), o Representante Escolar (US11), o Administrador (US12) e a escolha de perfil no cadastro (US13a). |
| 9 | **Métricas e qualidade.** João Lucas ficou de consolidar os dados das sessões e as respostas do formulário SUS. As métricas M1 a M5 foram registradas posteriormente no relatório da Sprint 9 (#179). As duas histórias consideradas na coleta possuem aceite registrado, mas o percentual de tarefas concluídas ficou abaixo da meta de 80%. Também foi discutido o registro dos testes e das correções decorrentes da inspeção de código. |
| 10 | **Organização da última sprint.** Eduardo ficou de organizar as tarefas por responsável e prioridade, dando preferência às entregas que impediam o andamento de outras. A equipe discutiu a redistribuição de atividades pendentes e a necessidade de concluir o trabalho antes da apresentação, considerando as provas e entregas das demais disciplinas. |
| 11 | **Segunda rodada de usabilidade.** A possibilidade de realizar outra rodada com estudantes foi discutida ao final da reunião. Posteriormente, a rodada foi cancelada por falta de tempo para organização e execução, sem que novos participantes fossem selecionados (#204). As métricas M6 a M12 ficaram restritas aos resultados da primeira rodada, e os quatro problemas identificados foram encaminhados para tratamento na Sprint 10. |

*Fonte: elaborado pelo grupo (2026).*

</center>

### Resultados da Sprint 9

<center>

**Tabela 04** - Resultados das métricas M1 a M5

| **Métrica** | **Meta** | **Resultado** |
| --- | --- | --- |
| M1 — Histórias concluídas | ≥ 80% | 100% (2/2) |
| M2 — Tarefas concluídas | ≥ 80% | 55% (11/20) |
| M3 — Defeitos por sprint | Queda a partir da Sprint 9 | 4 defeitos |
| M4 — Aprovação dos testes na CI | Nenhum PR integrado com a CI falhando | 91,67% (11/12) |
| M5 — Correção de defeitos | 100% antes da Review | 100% (1/1) em código, após a correção do D3 em 26/11 |

*Fonte: elaborado pelo grupo (2026).*

</center>

A M2 ficou abaixo da meta estabelecida. A distribuição de tarefas da Sprint 10 considera 11 de 20 tarefas concluídas (55%). O relatório da #179 apresenta também o cálculo com o escopo ajustado, desconsiderando a #195, que resulta em 57,89% (11/19).

Na M4, a execução que apresentou falha foi corrigida antes da integração do PR à developer. Na M5, a correção do D3 foi integrada após a reunião de 25/11, com a validação da confirmação de senha no backend.

<center>

**Tabela 05** - Resultados das métricas de usabilidade

| **Métrica** | **Meta** | **Resultado** |
| --- | --- | --- |
| M6 — Cliques até a disciplina | ≤ 3 | 2, 2 e 1 cliques |
| M7 — Cliques até a entrega | ≤ 3 | Não coletada |
| M8 — Taxa de sucesso | ≥ 80% | 83,3% ou 94,4%, conforme o critério de ajuda |
| M9 — Tempo até o próximo prazo | ≤ 30 segundos | 13 s, 66 s e 23 s |
| M10 — Acerto na leitura do progresso | ≥ 80% | 100% (3/3) |
| M11 — Nota SUS | ≥ 68 | 81,67 |
| M12 — Problemas de usabilidade | Nenhum problema grave pendente | 4 problemas, nenhum grave |

*Fonte: elaborado pelo grupo (2026).*

</center>

A M7 não foi coletada porque os participantes já estavam na página da disciplina ao iniciar a tarefa de localização da entrega. Na M9, um participante ultrapassou o limite de 30 segundos, com dificuldade para identificar a disciplina solicitada entre as matérias de exemplo. A confirmação dessa observação em uma nova rodada ficou inviabilizada pelo cancelamento da rodada 2.

<center>

**Tabela 06** - Problemas identificados na rodada 1

| **Problema** | **Gravidade** | **Encaminhamento** |
| --- | --- | --- |
| Botão de cadastro pouco visível | Moderado | Melhorar o fluxo de criação de conta (#195, PR #196) |
| Impossibilidade de visualizar a senha digitada | Moderado | Acrescentar opção de visualização da senha (#200) |
| Entrega concluída sem distinção visual da próxima | Leve | Destacar a mudança de situação da entrega (#201) |
| Nome no cadastro sem maiúscula inicial automática | Leve | Ajustar o preenchimento do nome |

*Fonte: elaborado pelo grupo (2026).*

</center>

O pedido de modo escuro ficou registrado no relatório de usabilidade, sem inclusão no escopo da Sprint 10, mantendo a identidade visual definida para o produto.

## 3. Compromissos

Os compromissos discutidos na reunião foram detalhados na distribuição de tarefas da Sprint 10, realizada posteriormente.

<center>

**Tabela 07** - Compromissos e seus responsáveis

| **N°** | **Compromisso** | **Responsável** | **Data** |
| --- | --- | --- | --- |
| 1 | Organizar a milestone, as issues e o Trello da Sprint 10, transferindo as pendências da Sprint 9 | Ana Jullia Barbara Mendes Lopes | 27/11/2026 |
| 2 | Concluir o registro das métricas M1 a M5 da Sprint 9 (#179) | Ana Jullia Barbara Mendes Lopes | 27/11/2026 |
| 3 | Registrar o cancelamento da segunda rodada de usabilidade (#204) | Ana Jullia Barbara Mendes Lopes | 27/11/2026 |
| 4 | Corrigir o registro do aceite da US13a e escrever os critérios da US11, US12 e US06b | Eduardo Viana Ribeiro da Silva | 27/11/2026 |
| 5 | Consolidar as métricas da Sprint 9 e atualizar o Documento de Visão v1.7 e o Documento de Arquitetura v1.5 | Eduardo Viana Ribeiro da Silva | 28/11/2026 |
| 6 | Publicar os resultados da primeira rodada de usabilidade (#172) | João Lucas R. Cabral | 27/11/2026 |
| 7 | Concluir o backend das anotações, com a migration V10 (#137) | Thiago Kauã de Sousa Cardoso | 28/11/2026 |
| 8 | Corrigir os problemas de usabilidade relacionados à senha e ao nome no cadastro | Pedro Lucas Souza Silva | 28/11/2026 |
| 9 | Corrigir a distinção visual das entregas concluídas (#201) | Gustavo Linhares Lima | 28/11/2026 |

*Fonte: elaborado pelo grupo (2026).*

</center>

O planejamento da Sprint 10 foi realizado de forma assíncrona, pelo WhatsApp e pelo Trello, com as tarefas formalizadas nas issues do GitHub. A ausência de uma reunião específica de Planning está registrada na #228.

## 4. Link da Gravação

A reunião foi gravada pelo Teams.

## 5. Próxima Reunião

A Review e a Retrospectiva final estão previstas para o dia 02/12/2026, conforme o calendário da Sprint 10, sem horário definido.

## 📑 Histórico de versão

| Versão | Data | Descrição | Autor | Revisor |
| :-: | :-----: | :------ | ---- | ------- |
| `1.0` | 29/11/2026 | Criação da ata, escrita depois da reunião | Ana Jullia Barbara Mendes Lopes | Revisão no pull request da ata |
