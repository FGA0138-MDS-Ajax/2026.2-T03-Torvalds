# Roteiro da apresentação final

| | |
|---|---|
| **Evento** | Apresentação final do cAnCHA ao professor |
| **Data** | 30/11/2026 |
| **Ambiente** | [Frontend publicado](https://cancha-frontend-ew8b.onrender.com) (Render), com o [backend](https://cancha-backend-07nv.onrender.com) e o banco no Neon |
| **Branch publicada** | `developer` |
| **Casos demonstrados** | CT-01 a CT-11, CT-13 e CT-14 (todos, menos o CT-12) |
| **Roteiro de referência** | [Documento de Visão](../documento-de-visao.md), seção 6.2 |
| **Duração prevista** | 20 a 25 minutos de demonstração, em doze blocos (0 a 11) |
| **Atualizado em** | 30/11/2026, depois da integração das entregas da Sprint 10 (PRs #232 a #244) |

Este roteiro organiza a demonstração do sistema em uma sequência única, pensada para que cada tela aberta sirva de evidência de um caso de teste da seção 6.2 do Documento de Visão. A ordem não é a numérica: ela segue o caminho natural de uso do produto, para que a navegação não precise voltar atrás.

Qualquer integrante do grupo pode conduzir a apresentação a partir deste documento.

## 1. Antes de começar

| Preparo | Por quê |
|---|---|
| **Acordar o backend 5 minutos antes**, abrindo o endereço publicado e esperando a resposta | O plano gratuito do Render suspende o serviço após 15 minutos sem uso, e a primeira resposta levou **176 s** na medição da Sprint 9. É o risco **R7** do Documento de Visão. Sem esse preparo, a primeira tela da apresentação fica em branco por quase três minutos |
| Abrir o navegador numa **aba anônima**, sem sessão ativa | O bloco 0 depende de o tutorial do primeiro acesso ainda não ter sido visto neste navegador: ele é guardado localmente e só dispara uma vez. Ensaiar na aba normal e apresentar na anônima |
| Ter em mente um **e-mail novo** para a conta criada ao vivo | O bloco 0 cria uma conta na frente do professor; um e-mail já cadastrado faria o cadastro ser recusado |
| Deixar uma segunda aba com o **resultado da CI** no GitHub Actions | Evidência do CT-09, sem precisar rodar os testes na hora |
| Ter à mão as credenciais do `aluno1@cancha.test` e do `aluno2@cancha.test` | A senha está no README do repositório |
| Conferir que **Química tem pelo menos uma entrega pendente** | O CT-07 depende de haver uma entrega para concluir ao vivo |
| **Confirmar que a conta de Administrador existe** e entrar com ela uma vez, antes de começar | O primeiro Administrador é criado no start da API a partir das variáveis `CANCHA_ADMIN_EMAIL` e `CANCHA_ADMIN_SENHA` do Render. **Se elas não estiverem configuradas, não existe Administrador nenhum** e os blocos 10 e 11 caem |
| **Criar antes uma conta de Representante Escolar** e pedir ao Administrador que a designe para uma disciplina | O Representante só vê disciplinas que o Administrador designou a ele. Sem esse preparo, o bloco 10 abre uma lista vazia |
| Ter uma **conta descartável** criada, para ser excluída ao vivo | O bloco 11 demonstra a exclusão de conta |
| Abrir o **DevTools na aba Rede**, minimizado | Entra em cena só no CT-08 |

**Contingência (R7):** se o ambiente publicado não responder, apresentar pelo ambiente local com `docker compose up`. A decisão precisa ser tomada antes de começar, não no meio da demonstração.

## 2. Sequência da demonstração

### Bloco 0 — Criar a conta e o tutorial do primeiro acesso (CT-11)

**Este bloco abre a apresentação**, porque é por aqui que um aluno de verdade entra no cAnCHA pela primeira vez. Ele também adianta parte do CT-11.

**O que fazer:** abrir o **Cadastro** e criar uma conta nova ao vivo, no perfil **Aluno**, com a matrícula UnB preenchida. Entrar com ela. O **tutorial do primeiro acesso abre sozinho** — percorrê-lo até o fim, sem pressa.

**O que dizer:** que o tutorial não é enfeite: ele responde ao **problema 1 da rodada 1 de usabilidade**, em que os participantes não entenderam, de cara, que era preciso criar uma conta e por onde começar depois dela. A tarefa de criação de conta foi a **única reprovada no critério de tempo da M8** (2 min 17 s, acima do limite de 2 minutos). O tutorial, o destaque do botão de cadastro e o campo de senha visível vieram todos dessa medição.

**O que o professor deve ver:** a conta sendo criada; o tutorial abrindo automaticamente e destacando, um a um, o Início, o painel, Matérias, Anotações, Agenda, o sino de avisos e as Configurações; e, ao fim, a conta nova já matriculada nas cinco matérias de exemplo, cada uma com **0% de progresso**.

> **Por que isso vale o tempo:** é o único momento da apresentação que liga, numa frase, os testes com usuários a uma funcionalidade concreta do produto. A sequência é "medimos → achamos um problema → construímos a resposta", e ela aparece na tela, não num slide.
>
> O tutorial pode ser revisto a qualquer momento nas **Configurações**, o que vale mencionar: quem pulou não fica sem ele.

**Atenção:** o tutorial dispara uma vez por navegador, guardado localmente. Se você ensaiar nesta mesma máquina, **ensaie numa aba anônima**, ou o tutorial não abrirá na hora da apresentação. As contas preparadas de antemão também já estão com ele marcado como visto.

### Bloco 1 — Entrada no sistema (CT-01)

**O que fazer:** sair da conta nova. Na tela de login, entrar primeiro com uma senha errada. Depois, entrar com a senha correta do `aluno1`, que tem a carga de exemplo com entregas em situações variadas.

**O que dizer:** que o sistema distingue a credencial inválida sem revelar qual dos dois campos está errado, e que as telas internas são protegidas.

**O que o professor deve ver:** a mensagem "E-mail ou senha inválidos", permanecendo no login; em seguida, o Início carregando.

> **Se quiser reforçar:** colar o endereço do Início numa aba anônima, sem sessão, e mostrar que o sistema devolve ao login. É o passo 5 do CT-01 e demonstra a proteção de rota, não só a tela de erro.

### Bloco 2 — Início e disciplinas (CT-02)

**O que fazer:** percorrer o Início com o mouse, sem clicar, apontando os cinco cards de disciplina e a lista de próximas entregas. Abrir o **sino de avisos** e mostrar as entregas mais urgentes.

**O que dizer:** que as disciplinas vêm das matrículas do aluno autenticado, e que outro aluno vê outro conjunto. O sino lê as mesmas próximas entregas do Início, as mais urgentes primeiro.

**O que o professor deve ver:** cinco cards — Matemática, Português, História, Física e Química — e o sino com as entregas que estão chegando.

> **Diferença do bloco 0:** aqui o Início está cheio, com entregas em todas as situações. A conta nova do bloco 0 mostra o estado inicial, com 0%; o `aluno1` mostra o produto em uso. Vale dizer isso em voz alta, para o contraste ficar claro.

### Bloco 3 — Navegação em até 3 cliques (CT-04)

**O que fazer:** este é o bloco que exige mais disciplina de execução. **Contar os cliques em voz alta** ao ir do Início até a página de Química.

**O que dizer:** que o limite de 3 cliques é o requisito **REQ-02**, nascido do problema de usabilidade que motivou o produto, e que ele é medido, não suposto — é a métrica **M6**, que na rodada 1 de usabilidade ficou em 2, 2 e 1 clique com os três participantes.

**O que o professor deve ver:** a disciplina abrindo em 2 cliques.

> **Observação honesta, se perguntarem:** um dos participantes da rodada 1 chegou em **1 clique**, por um caminho que o roteiro não previa — o banner da matéria na própria tela inicial. Vale mencionar: mostra que a medição encontrou comportamento real, não só o esperado.

### Bloco 4 — Página da disciplina (CT-03)

**O que fazer:** já em Química, mostrar a lista de entregas e, depois, abrir o primeiro material de apoio.

**O que dizer:** que as entregas saem ordenadas por prazo, com as atrasadas em destaque no topo, e que o material abre em nova aba.

**O que o professor deve ver:** entregas com título, tipo, prazo e situação, as atrasadas destacadas; o material abrindo em outra aba.

### Bloco 5 — Agenda e o filtro por matéria (CT-05)

**O que fazer:** abrir a Agenda. Passar pelas vistas disponíveis (Mês, Semana, Lista e Quadro). Em uma delas, **desmarcar uma matéria no filtro**; depois deixar só duas marcadas. Com o filtro ativo, **arrastar um cartão de coluna**. Por fim, limpar o filtro.

**O que dizer:** que o filtro vale em todas as vistas e que mover o cartão grava a situação sem perder o filtro — foi exatamente o ponto que o CT-05 passou a cobrir na Sprint 9.

**O que o professor deve ver:** a matéria desmarcada desaparecendo, a ordem por prazo mantida, o cartão mudando de coluna com o filtro preservado.

> **Este é o bloco mais forte da demonstração.** Reúne a US04a, a US04b e a US05a numa interação só, e é a tela mais trabalhada do produto. Se o tempo apertar, é o último a ser cortado.

### Bloco 6 — Anotações, nas duas formas de ver (CT-06)

**O que fazer:** dentro de Química, criar uma anotação e editá-la. Depois, abrir a tela de **Anotações** no menu, onde aparecem as anotações de todas as matérias.

**O que dizer:** que a US06 tem as duas formas de consulta — o caderno da disciplina e a visão geral — e que a anotação é privada do aluno.

**O que o professor deve ver:** a anotação criada com data, o texto editado salvo, e a mesma anotação aparecendo na tela geral identificada pela matéria.

> **Entregue na Sprint 10**, back-end e front-end (migration V10, PR #203 e PR #196). É a funcionalidade mais recente do produto — vale dizer isso.

### Bloco 7 — Progresso calculado ao vivo (CT-07 e CT-10)

**O que fazer:** antes de clicar, **ler em voz alta** o progresso atual de Química e o do semestre. Então concluir uma entrega pendente. Ler os dois valores de novo.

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

### Bloco 10 — Cadastro com escolha de perfil e o Representante Escolar (CT-11 e CT-13)

Aqui a apresentação troca de perfil. Convém **sair da conta do aluno** antes de começar.

**O que fazer:** voltar ao Cadastro e, desta vez, escolher o perfil **Representante Escolar** — mostrando que o campo de matrícula UnB **desaparece**, porque matrícula é coisa de aluno. Depois, entrar com a conta de Representante preparada antes: abrir a lista de disciplinas sob sua responsabilidade, **publicar uma atividade** numa delas e mostrar os **alunos da turma**.

**O que dizer:** que o cadastro escolhe entre dois perfis e que o terceiro, o Administrador, **não pode ser escolhido no cadastro** — a tentativa é recusada com HTTP 400 no back-end, não só escondida na tela. E que o Representante só alcança as disciplinas que o Administrador designou a ele.

**O que o professor deve ver:** o campo de matrícula desaparecendo ao trocar o perfil; o menu lateral do Representante, **diferente do menu do Aluno**; a atividade publicada aparecendo na disciplina.

> **O bloco 0 já criou uma conta de Aluno.** Aqui a graça é o contraste: o mesmo formulário, outro perfil, outro campo, outro menu depois de entrar. Não repita a criação completa — basta trocar o perfil e apontar a diferença.

> **Ponto forte:** a atividade publicada aqui pelo Representante é a mesma que o aluno veria na página da disciplina. Se o tempo permitir, vale entrar de novo como aluno e mostrar a atividade recém-publicada — fecha o ciclo entre os dois perfis.

### Bloco 11 — Administração de contas e disciplinas (CT-14)

**O que fazer:** entrar com a conta de Administrador. Mostrar a **lista de contas** com perfil e situação. Alterar o perfil de uma conta. **Desativar** a conta descartável e tentar entrar com ela, mostrando que o login é recusado. Depois, criar uma disciplina e **designar um Representante** para ela.

**O que dizer:** que a autorização é verificada no back-end, por papel, e não apenas escondida na interface — cada rota do Administrador responde 403 para Aluno e Representante. E que o primeiro Administrador nasce de variáveis de ambiente, nunca de senha no repositório.

**O que o professor deve ver:** a lista de contas, o login da conta desativada sendo recusado e a disciplina nova aparecendo para o Representante designado.

> **Se quiser fechar com força:** tentar abrir `/admin` com a conta de aluno. A rota por papel devolve o aluno às telas dele. É a demonstração mais curta e mais convincente da autorização.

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

**Esta seção e o bloco 0 contam a mesma história.** Se o tempo permitir, vale ligá-las: o tutorial que o professor viu abrir sozinho é a resposta ao problema 1 desta tabela. Dito nessa ordem — primeiro a medição, depois a tela — o argumento fica mais forte do que qualquer afirmação sobre usabilidade.

## 4. O que não demonstrar, e o que dizer se for perguntado

Dos catorze casos de teste, **treze são demonstráveis**. Só um ficou de fora.

| Caso | Funcionalidade | Situação |
|---|---|---|
| **CT-12** | Criar disciplinas próprias pelo aluno (US13b) | **Não entrou.** O `POST /disciplinas` não existe: o controlador do aluno só tem o `GET` |

**O que dizer, se perguntarem pela US13b:** que a criação de disciplinas foi implementada, mas **pelo Administrador**, não pelo aluno — é o que o bloco 11 demonstra. A decisão faz sentido no modelo que o produto acabou adotando: o Administrador cria a disciplina e designa os Representantes que cuidam dela, e o Representante matricula os alunos e publica os conteúdos. Uma disciplina criada pelo próprio aluno, isolada e sem conteúdo, perdeu a função quando esse fluxo institucional entrou. Por decisão do PO em 30/11, a história saiu do escopo do projeto, e o CT-12 fica escrito para o caso de ela ser retomada.

**Se perguntarem por que as disciplinas de exemplo são Matemática, Português e História:** a carga foi renomeada em 29/11 (migration V13) de nomes de disciplinas da UnB para nomes de matérias de escola. O produto atende o aluno de EaD em geral, e matérias escolares são mais fáceis de reconhecer numa demonstração do que "Teoria dos Números" ou "Projeto Integrador em Engenharia". Foi decisão do grupo, registrada no comentário da própria migration.

**Sobre a rodada 2 de usabilidade:** foi cancelada por falta de disponibilidade da equipe no encerramento do semestre — o risco **R1** do Documento de Visão, registrado na #204. O projeto encerra com uma rodada de testes com usuários, e essa limitação está registrada no próprio relatório da rodada 1, não escondida.

## 5. Divisão sugerida da fala

A sequência tem doze blocos, do 0 ao 11. Uma divisão possível, se o grupo quiser dividir a condução:

| Quem | Blocos |
|---|---|
| Quem conduzir a demonstração funcional | 0 a 7 (cadastro e tutorial até o progresso), no perfil Aluno |
| Quem conduzir a parte técnica | 8 e 9 (integração e testes) |
| Quem implementou os perfis | 10 e 11 (Representante e Administrador) |
| Analista de Qualidade | Seção 3 (resultados de usabilidade) e as respostas da seção 4 |

O importante é que **uma pessoa só** fique com o mouse durante os blocos 0 a 7: a contagem de cliques do CT-04 e a sequência de telas perdem o sentido se a condução trocar de mão no meio.

**Se o tempo apertar**, a ordem de corte é: bloco 8 (integração, resumido a uma chamada), depois a seção 3, depois o bloco 9. Os blocos **0** (cadastro e tutorial), 5 (Agenda), 7 (progresso) e 11 (autorização por perfil) são os que mais mostram produto e devem ser os últimos a sair.

Se for preciso encurtar o bloco 0 sem perdê-lo, percorra o tutorial até o passo do painel e depois pule para o fim: os primeiros cartões já mostram o recurso, e o argumento da medição se faz numa frase.

## Referências

BANGOR, A.; KORTUM, P.; MILLER, J. Determining what individual SUS scores mean: adding an adjective rating scale. **Journal of Usability Studies**, v. 4, n. 3, p. 114-123, 2009.
