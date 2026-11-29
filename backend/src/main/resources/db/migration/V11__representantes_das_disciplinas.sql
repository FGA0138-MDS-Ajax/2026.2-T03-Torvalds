-- Turmas: o Administrador cria a disciplina e escolhe quais Representantes Escolares
-- cuidam dela. O Representante publica os conteúdos e matricula os alunos.

-- Aponta para usuario porque a tabela representante_escolar só nasce na V12; a API
-- remove o vínculo quando a conta deixa de ser Representante.
CREATE TABLE disciplina_representante (
    disciplina_id    BIGINT NOT NULL,
    representante_id BIGINT NOT NULL,
    CONSTRAINT pk_disciplina_representante PRIMARY KEY (disciplina_id, representante_id),
    CONSTRAINT fk_disc_rep_disciplina
        FOREIGN KEY (disciplina_id) REFERENCES disciplina (id) ON DELETE CASCADE,
    CONSTRAINT fk_disc_rep_usuario
        FOREIGN KEY (representante_id) REFERENCES usuario (id) ON DELETE CASCADE
);

CREATE INDEX ix_disciplina_representante_usuario ON disciplina_representante (representante_id);
