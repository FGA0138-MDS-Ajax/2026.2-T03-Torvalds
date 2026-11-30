-- Perfis Representante Escolar e Administrador, estado ativo das contas e autoria
-- das entregas e dos materiais (#213, US11 e US12).
--
-- A V11 cria o vínculo entre as disciplinas e os Representantes que cuidam delas.

-- Toda conta nasce ativa; o Administrador pode desativá-la (US12).
ALTER TABLE usuario ADD COLUMN ativo BOOLEAN NOT NULL DEFAULT TRUE;

-- Cada perfil tem a sua tabela filha, como o aluno (herança por junção, V1).
-- Os valores do papel já são aceitos pela restrição ck_usuario_papel da V1.
CREATE TABLE representante_escolar (
    id  BIGINT PRIMARY KEY,
    CONSTRAINT fk_representante_escolar_usuario
        FOREIGN KEY (id) REFERENCES usuario (id) ON DELETE CASCADE
);

CREATE TABLE administrador_sistema (
    id  BIGINT PRIMARY KEY,
    CONSTRAINT fk_administrador_sistema_usuario
        FOREIGN KEY (id) REFERENCES usuario (id) ON DELETE CASCADE
);

-- Quem publicou a entrega ou o material. Fica vazio na carga de exemplo e,
-- se a conta do autor for excluída, o conteúdo permanece sem autor.
ALTER TABLE entrega ADD COLUMN autor_id BIGINT;
ALTER TABLE entrega ADD CONSTRAINT fk_entrega_autor
    FOREIGN KEY (autor_id) REFERENCES usuario (id) ON DELETE SET NULL;

ALTER TABLE conteudo ADD COLUMN autor_id BIGINT;
ALTER TABLE conteudo ADD CONSTRAINT fk_conteudo_autor
    FOREIGN KEY (autor_id) REFERENCES usuario (id) ON DELETE SET NULL;
