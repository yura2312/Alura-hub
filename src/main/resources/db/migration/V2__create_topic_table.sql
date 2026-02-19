CREATE TABLE topico
(
    id           BIGINT AUTO_INCREMENT PRIMARY KEY ,
    titulo       VARCHAR(100) NOT NULL,
    mensagem     TEXT         NOT NULL,
    data_criacao DATETIME     NOT NULL,
    status       VARCHAR(100) NOT NULL,
    autor_id     BIGINT NOT NULL,
    curso        VARCHAR(100) NOT NULL,
    CONSTRAINT fk_topico_autor FOREIGN KEY (autor_id) REFERENCES users(id)
);