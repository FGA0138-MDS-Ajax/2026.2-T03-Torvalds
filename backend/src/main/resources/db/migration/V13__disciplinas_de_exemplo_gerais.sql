-- Disciplinas de exemplo com nomes de matérias de escola, mais fáceis de explicar na
-- apresentação (decisão do grupo em 29/11). O aluno novo continua já matriculado nelas
-- ("grade montada"). Entregas e materiais da carga ganham títulos e links coerentes.
-- Só muda o que ainda está como veio da carga (mesmo nome e mesmo título).

UPDATE disciplina SET nome = 'Matemática' WHERE nome = 'Compiladores' AND periodo_letivo = '2026.2';
UPDATE disciplina SET nome = 'Português' WHERE nome = 'Gestão e Produção da Qualidade' AND periodo_letivo = '2026.2';
UPDATE disciplina SET nome = 'História' WHERE nome = 'Projeto Integrador em Engenharia' AND periodo_letivo = '2026.2';
UPDATE disciplina SET nome = 'Física' WHERE nome = 'Teoria dos Números' AND periodo_letivo = '2026.2';
UPDATE disciplina SET nome = 'Química' WHERE nome = 'Métodos de Desenvolvimento de Software' AND periodo_letivo = '2026.2';

-- Matemática: entregas
UPDATE entrega SET titulo = 'Lista 2: funções', descricao = 'Domínio, imagem e gráficos de funções.'
    WHERE titulo = 'Lista 2: análise léxica'
      AND disciplina_id = (SELECT id FROM disciplina WHERE nome = 'Matemática' AND periodo_letivo = '2026.2');
UPDATE entrega SET titulo = 'Trabalho: estatística da turma', descricao = 'Coletar dados da turma e montar tabelas e gráficos.'
    WHERE titulo = 'Trabalho: analisador sintático'
      AND disciplina_id = (SELECT id FROM disciplina WHERE nome = 'Matemática' AND periodo_letivo = '2026.2');
UPDATE entrega SET titulo = 'Prova 2 de Matemática', descricao = 'Funções, porcentagem e estatística.'
    WHERE titulo = 'Prova 2 de Compiladores'
      AND disciplina_id = (SELECT id FROM disciplina WHERE nome = 'Matemática' AND periodo_letivo = '2026.2');

-- Português: entregas
UPDATE entrega SET titulo = 'Resenha crítica', descricao = 'Resenha de um conto brasileiro à escolha.'
    WHERE titulo = 'Estudo de caso: ISO 9001'
      AND disciplina_id = (SELECT id FROM disciplina WHERE nome = 'Português' AND periodo_letivo = '2026.2');
UPDATE entrega SET titulo = 'Lista: concordância verbal', descricao = 'Exercícios de concordância e regência.'
    WHERE titulo = 'Lista: ferramentas da qualidade'
      AND disciplina_id = (SELECT id FROM disciplina WHERE nome = 'Português' AND periodo_letivo = '2026.2');
UPDATE entrega SET titulo = 'Lista 1: interpretação de texto', descricao = 'Leitura e interpretação de crônicas.'
    WHERE titulo = 'Lista 1: conceitos de qualidade'
      AND disciplina_id = (SELECT id FROM disciplina WHERE nome = 'Português' AND periodo_letivo = '2026.2');
UPDATE entrega SET titulo = 'Seminário: Machado de Assis', descricao = 'Apresentar uma obra do autor para a turma.'
    WHERE titulo = 'Seminário: Seis Sigma'
      AND disciplina_id = (SELECT id FROM disciplina WHERE nome = 'Português' AND periodo_letivo = '2026.2');
UPDATE entrega SET titulo = 'Prova 2 de Português', descricao = 'Gramática, interpretação e redação.'
    WHERE titulo = 'Prova 2 de Qualidade'
      AND disciplina_id = (SELECT id FROM disciplina WHERE nome = 'Português' AND periodo_letivo = '2026.2');

-- História: entregas
UPDATE entrega SET titulo = 'Proposta de pesquisa', descricao = 'Tema, pergunta e fontes da pesquisa do grupo.'
    WHERE titulo = 'Proposta do projeto'
      AND disciplina_id = (SELECT id FROM disciplina WHERE nome = 'História' AND periodo_letivo = '2026.2');
UPDATE entrega SET titulo = 'Fichamento de leituras', descricao = 'Resumo das leituras do mês.'
    WHERE titulo = 'Diário de bordo'
      AND disciplina_id = (SELECT id FROM disciplina WHERE nome = 'História' AND periodo_letivo = '2026.2');
UPDATE entrega SET titulo = 'Relatório parcial da pesquisa', descricao = 'Andamento da pesquisa e próximos passos.'
    WHERE titulo = 'Relatório parcial do PI'
      AND disciplina_id = (SELECT id FROM disciplina WHERE nome = 'História' AND periodo_letivo = '2026.2');
UPDATE entrega SET titulo = 'Linha do tempo do Brasil Império', descricao = 'Linha do tempo com fatos e fontes de cada período.'
    WHERE titulo = 'Protótipo funcional'
      AND disciplina_id = (SELECT id FROM disciplina WHERE nome = 'História' AND periodo_letivo = '2026.2');
UPDATE entrega SET titulo = 'Apresentação final da pesquisa', descricao = 'Apresentar a pesquisa para a turma.'
    WHERE titulo = 'Apresentação final do PI'
      AND disciplina_id = (SELECT id FROM disciplina WHERE nome = 'História' AND periodo_letivo = '2026.2');

-- Física: entregas
UPDATE entrega SET titulo = 'Lista 2: leis de Newton', descricao = 'Força, massa e aceleração.'
    WHERE titulo = 'Lista 2: divisibilidade'
      AND disciplina_id = (SELECT id FROM disciplina WHERE nome = 'Física' AND periodo_letivo = '2026.2');
UPDATE entrega SET titulo = 'Lista 1: cinemática', descricao = 'Velocidade, aceleração e gráficos do movimento.'
    WHERE titulo = 'Lista 1: indução e boa ordenação'
      AND disciplina_id = (SELECT id FROM disciplina WHERE nome = 'Física' AND periodo_letivo = '2026.2');
UPDATE entrega SET titulo = 'Lista 3: energia', descricao = 'Trabalho, energia cinética e potencial.'
    WHERE titulo = 'Lista 3: congruências'
      AND disciplina_id = (SELECT id FROM disciplina WHERE nome = 'Física' AND periodo_letivo = '2026.2');
UPDATE entrega SET titulo = 'Prova 1 de Física', descricao = 'Cinemática e leis de Newton.'
    WHERE titulo = 'Prova 1 de Teoria dos Números'
      AND disciplina_id = (SELECT id FROM disciplina WHERE nome = 'Física' AND periodo_letivo = '2026.2');
UPDATE entrega SET titulo = 'Prova 2 de Física', descricao = 'Energia e quantidade de movimento.'
    WHERE titulo = 'Prova 2 de Teoria dos Números'
      AND disciplina_id = (SELECT id FROM disciplina WHERE nome = 'Física' AND periodo_letivo = '2026.2');

-- Química: entregas
UPDATE entrega SET titulo = 'Relatório: tabela periódica', descricao = 'Propriedades dos elementos de uma família.'
    WHERE titulo = 'Documento de Arquitetura'
      AND disciplina_id = (SELECT id FROM disciplina WHERE nome = 'Química' AND periodo_letivo = '2026.2');
UPDATE entrega SET titulo = 'Relatório de laboratório 1', descricao = 'Separação de misturas.'
    WHERE titulo = 'Documento de Visão'
      AND disciplina_id = (SELECT id FROM disciplina WHERE nome = 'Química' AND periodo_letivo = '2026.2');
UPDATE entrega SET titulo = 'Relatório de laboratório 1 corrigido', descricao = 'Aplicar as correções do professor.'
    WHERE titulo = 'Documento de Visão corrigido'
      AND disciplina_id = (SELECT id FROM disciplina WHERE nome = 'Química' AND periodo_letivo = '2026.2');
UPDATE entrega SET titulo = 'Prova 1 de Química', descricao = 'Matéria, misturas e tabela periódica.'
    WHERE titulo = 'Prova 1 de MDS'
      AND disciplina_id = (SELECT id FROM disciplina WHERE nome = 'Química' AND periodo_letivo = '2026.2');
UPDATE entrega SET titulo = 'Relatório de laboratório 2', descricao = 'Reações químicas no dia a dia.'
    WHERE titulo = 'Release do incremento'
      AND disciplina_id = (SELECT id FROM disciplina WHERE nome = 'Química' AND periodo_letivo = '2026.2');
UPDATE entrega SET titulo = 'Trabalho: química ambiental', descricao = 'Pesquisa sobre poluentes da água.'
    WHERE titulo = 'Roteiro de testes funcionais'
      AND disciplina_id = (SELECT id FROM disciplina WHERE nome = 'Química' AND periodo_letivo = '2026.2');
UPDATE entrega SET titulo = 'Prova 2 de Química', descricao = 'Ligações químicas e reações.'
    WHERE titulo = 'Prova 2 de MDS'
      AND disciplina_id = (SELECT id FROM disciplina WHERE nome = 'Química' AND periodo_letivo = '2026.2');

-- Matemática: materiais
UPDATE conteudo SET titulo = 'GeoGebra', tipo = 'Ferramenta', url_ou_arquivo = 'https://www.geogebra.org/'
    WHERE titulo = 'ANTLR'
      AND disciplina_id = (SELECT id FROM disciplina WHERE nome = 'Matemática' AND periodo_letivo = '2026.2');
UPDATE conteudo SET titulo = 'Khan Academy: Matemática', tipo = 'Vídeo', url_ou_arquivo = 'https://pt.khanacademy.org/math'
    WHERE titulo = 'Introdução aos compiladores'
      AND disciplina_id = (SELECT id FROM disciplina WHERE nome = 'Matemática' AND periodo_letivo = '2026.2');

-- Português: materiais
UPDATE conteudo SET titulo = 'Domínio Público: obras literárias', tipo = 'Livro', url_ou_arquivo = 'https://www.dominiopublico.gov.br/'
    WHERE titulo = 'Ferramentas da qualidade'
      AND disciplina_id = (SELECT id FROM disciplina WHERE nome = 'Português' AND periodo_letivo = '2026.2');
UPDATE conteudo SET titulo = 'Academia Brasileira de Letras', tipo = 'Leitura', url_ou_arquivo = 'https://www.academia.org.br/'
    WHERE titulo = 'Recursos de qualidade'
      AND disciplina_id = (SELECT id FROM disciplina WHERE nome = 'Português' AND periodo_letivo = '2026.2');

-- História: materiais
UPDATE conteudo SET titulo = 'Brasiliana Fotográfica', tipo = 'Documentação', url_ou_arquivo = 'https://brasilianafotografica.bn.gov.br/'
    WHERE titulo = 'Documentação do GitHub'
      AND disciplina_id = (SELECT id FROM disciplina WHERE nome = 'História' AND periodo_letivo = '2026.2');
UPDATE conteudo SET titulo = 'Arquivo Nacional', tipo = 'Documentação', url_ou_arquivo = 'https://www.gov.br/arquivonacional/pt-br'
    WHERE titulo = 'Guia do Git'
      AND disciplina_id = (SELECT id FROM disciplina WHERE nome = 'História' AND periodo_letivo = '2026.2');

-- Física: materiais
UPDATE conteudo SET titulo = 'PhET: simulações de Física', tipo = 'Ferramenta', url_ou_arquivo = 'https://phet.colorado.edu/pt_BR/'
    WHERE titulo = 'The Prime Pages'
      AND disciplina_id = (SELECT id FROM disciplina WHERE nome = 'Física' AND periodo_letivo = '2026.2');
UPDATE conteudo SET titulo = 'Khan Academy: Física', tipo = 'Vídeo', url_ou_arquivo = 'https://pt.khanacademy.org/science/physics'
    WHERE titulo = 'Number Theory'
      AND disciplina_id = (SELECT id FROM disciplina WHERE nome = 'Física' AND periodo_letivo = '2026.2');

-- Química: materiais
UPDATE conteudo SET titulo = 'Tabela periódica interativa', tipo = 'Ferramenta', url_ou_arquivo = 'https://ptable.com/?lang=pt'
    WHERE titulo = 'Princípios ágeis'
      AND disciplina_id = (SELECT id FROM disciplina WHERE nome = 'Química' AND periodo_letivo = '2026.2');
UPDATE conteudo SET titulo = 'Química Nova na Escola', tipo = 'Leitura', url_ou_arquivo = 'https://qnesc.sbq.org.br/'
    WHERE titulo = 'Scrum Guide'
      AND disciplina_id = (SELECT id FROM disciplina WHERE nome = 'Química' AND periodo_letivo = '2026.2');
