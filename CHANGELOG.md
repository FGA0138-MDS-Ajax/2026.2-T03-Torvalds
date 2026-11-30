# Changelog

Mudanças de cada versão do cAnCHA. As notas completas estão nas [releases do GitHub](https://github.com/FGA0138-MDS-Ajax/2026.2-T03-Torvalds/releases).

## [1.0.0] — 30/11/2026

Versão final do projeto, com as entregas das Sprints 8, 9 e 10.

### Histórias entregues

- **US04b** · Filtrar a agenda por disciplina (#85): o filtro por matéria vale em todas as vistas da Agenda, inclusive no Quadro.
- **US13a** · Criar a minha conta (#155): cadastro com matrícula UnB opcional, escolha de perfil (Aluno ou Representante Escolar), confirmação de senha validada também no backend e avisos de e-mail ou matrícula já cadastrados.
- **US06a** · Criar e consultar as minhas anotações (#86): dentro da página de cada matéria e na tela Anotações, que reúne as matérias do aluno, com busca.
- **US06b** · Editar e excluir as minhas anotações (#250), com confirmação antes de excluir.
- **US11** · Publicar conteúdos como Representante Escolar (#248): publica atividades e materiais e matricula os alunos nas turmas que o Administrador lhe designa; só altera o que ele mesmo publicou.
- **US12** · Administrar contas e disciplinas (#249): muda o perfil das contas, desativa e exclui contas, concede o perfil de Administrador, cria e edita disciplinas e designa os Representantes.

### Principais entregas

- Perfis Aluno, Representante Escolar e Administrador, com autorização por perfil no backend; conta desativada não entra.
- Primeiro Administrador criado a partir de variáveis de ambiente, sem senha no repositório.
- Melhorias de usabilidade a partir dos testes com usuários: novo Início, avisos das entregas urgentes, tutorial do primeiro acesso, mostrar senha no login e no cadastro, entrega concluída em destaque e texto que acompanha o tamanho de fonte escolhido.
- Acessibilidade: páginas em português, título por tela e contraste de pelo menos 4,5:1.
- Dados de exemplo com prazos relativos à data de implantação e matérias gerais (Matemática, Português, História, Física e Química).
- Migrations V8 a V13: matrícula UnB opcional, prazos de exemplo, anotações, turmas dos Representantes, perfis e autoria, e matérias gerais.
- Qualidade: cobertura do frontend medida na CI, cobertura mínima do JaCoCo, correções da inspeção de código (DEF-041 e DEF-044) e monitor externo do backend.

### Fora desta versão

- **US13b** · Criar as minhas disciplinas (#156): retirada do escopo por decisão do Product Owner em 30/11/2026, porque as disciplinas passaram a ser criadas pelo Administrador.

## [0.1.1] — 11/11/2026

- **US04a** · Agenda Kanban completa: mover um cartão de coluna, arrastando ou pelo seletor "Mover para", muda a situação da entrega (#89, PR #109).
- Cada coluna da Agenda fica ordenada pelo prazo.

## [0.1.0] — 11/11/2026

Primeira release do cAnCHA (Sprint 7).

- **US01** · Ver minhas disciplinas no Início (#78).
- **US03a** · Ver as entregas da disciplina (#80).
- **US03b** · Materiais da disciplina (#30).
- **US05a** · Marcar uma entrega como concluída (#83).
- **US05b** · Progresso por disciplina e no semestre (#84).
- **US08** · Login do aluno (#18).
- **US09** · Ver as próximas entregas no Início (#81).
- Login com JWT, API REST de disciplinas, entregas, agenda e progresso, telas Início, Matérias, disciplina e Agenda, CI e deploy no Render.

[1.0.0]: https://github.com/FGA0138-MDS-Ajax/2026.2-T03-Torvalds/compare/v0.1.1...v1.0.0
[0.1.1]: https://github.com/FGA0138-MDS-Ajax/2026.2-T03-Torvalds/compare/v0.1.0...v0.1.1
[0.1.0]: https://github.com/FGA0138-MDS-Ajax/2026.2-T03-Torvalds/releases/tag/v0.1.0
