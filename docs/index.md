# cAnCHA

Plataforma web para estudantes de Ensino a Distância (EaD) que organiza a vida acadêmica como um caderno: o aluno encontra disciplinas, prazos e progresso com poucos cliques, num só lugar.

Projeto do Grupo Torvalds (Turma 03) na disciplina Métodos de Desenvolvimento de Software (MDS), 2026.2, com o professor Ricardo Ajax.

## O problema

No EaD, quase tudo acontece dentro de ambientes virtuais e sistemas acadêmicos separados. Com menus profundos e prazos espalhados entre plataformas, o aluno perde tempo para achar conteúdos, esquece entregas e não sabe quanto já avançou. O cAnCHA reorganiza essa informação a partir da perspectiva do aluno. A análise completa do problema está na seção 1 do [Documento de Visão](documento-de-visao.md).

## O que já funciona

A versão 1.0.0, publicada no Render, traz:

- **Criação de conta**, com a escolha do perfil Aluno ou Representante Escolar, e **login**, também com as contas de teste.
- **Início** com as disciplinas, as próximas entregas e o progresso do semestre, com um tutorial no primeiro acesso.
- **Página da disciplina** com as entregas e os materiais, a no máximo 3 cliques do Início.
- **Agenda** com as entregas de todas as disciplinas, nas vistas Mês, Semana, Lista e Quadro, com filtro por matéria; mover um cartão no Quadro muda a situação da entrega.
- **Progresso** por disciplina e no semestre, calculado a partir das entregas concluídas.
- **Anotações** dentro de cada matéria e na tela Anotações, que reúne as matérias, com edição, exclusão e busca.
- **Representante Escolar**, que publica atividades e materiais e matricula os alunos nas turmas que o Administrador lhe designa.
- **Administrador**, que gerencia as contas, os perfis e as disciplinas.

A criação de disciplinas pelo próprio aluno (US13b) saiu do escopo do projeto. O backlog completo e o cronograma estão no Documento de Visão.

## Onde acessar

- **Aplicação publicada:** [cancha-frontend-ew8b.onrender.com](https://cancha-frontend-ew8b.onrender.com). No plano gratuito do Render, a API pode levar alguns minutos para responder no primeiro acesso.
- **Repositório:** [FGA0138-MDS-Ajax/2026.2-T03-Torvalds](https://github.com/FGA0138-MDS-Ajax/2026.2-T03-Torvalds)

## Documentação

| Documento | O que tem |
|---|---|
| [Documento de Visão](documento-de-visao.md) | Problema, escopo, backlog priorizado, cronograma das sprints, métricas e estratégia de testes |
| [Documento de Arquitetura](documento-de-arquitetura.md) | Estilo arquitetural, tecnologias, metas e as visões de casos de uso, lógica, de classes, de componentes e de implantação |
| [Atas de reunião](atas-reuniao/index.md) | Registro das reuniões do grupo |
| [Relatórios de testes](testes/relatorio-sprint-9.md) | Execução dos casos de teste funcionais, nas Sprints 7 e 9 |
| [Materiais da rodada 1 de usabilidade](testes/rodada-1-usabilidade.md) | Roteiro do facilitador, gabarito, modelo de planilha do observador e formulário SUS |
| [Roteiro da apresentação final](testes/roteiro-apresentacao-final.md) | Passo a passo da demonstração da versão 1.0.0, com os três perfis |
| [Registro de métricas](metricas/metricas-m1-m5-sprint-9.md) | Valores das métricas do GQM por sprint; o da Sprint 9 reúne M1 a M12, com a rodada 1 de usabilidade |

## Como o grupo trabalha

O grupo usa Scrum com práticas do XP, em sprints de uma semana, com Planning, Review e Retrospectiva. O backlog é priorizado com MoSCoW, e cada tarefa entra por pull request, com a integração contínua passando e a aprovação de um integrante que não fez a tarefa.

## Tecnologias

| Camada | Tecnologia |
|---|---|
| Frontend | React com Vite |
| Backend | Java 21 e Spring Boot (API REST) |
| Banco de dados | PostgreSQL, com migrações Flyway |
| Autenticação | Spring Security com JWT |
| Integração contínua | GitHub Actions |
| Publicação | Render, com o banco no Neon |

## Equipe

| Integrante | Função |
|---|---|
| Ana Jullia Barbara Mendes Lopes | Scrum Master e QA |
| Eduardo Viana Ribeiro da Silva | Product Owner |
| Gustavo Linhares Lima | Desenvolvedor |
| Jefferson de Souza Reis | Desenvolvedor |
| João Lucas R. Cabral | Designer e QA |
| Pedro Henrique Galdino de Andrade Wollmann | Desenvolvedor |
| Pedro Lucas Souza Silva | Desenvolvedor |
| Thiago Kauã de Sousa Cardoso | Desenvolvedor |
