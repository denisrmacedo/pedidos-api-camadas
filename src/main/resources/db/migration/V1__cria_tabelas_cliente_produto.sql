CREATE TABLE cliente (
                         id            BIGSERIAL PRIMARY KEY,
                         nome          VARCHAR(120) NOT NULL,
                         email         VARCHAR(160) NOT NULL UNIQUE,
                         data_cadastro TIMESTAMP    NOT NULL
);

CREATE TABLE produto (
                         id        BIGSERIAL PRIMARY KEY,
                         nome      VARCHAR(120)   NOT NULL,
                         descricao VARCHAR(500),
                         preco     NUMERIC(12, 2) NOT NULL CHECK (preco > 0),
                         estoque   INTEGER        NOT NULL CHECK (estoque >= 0),
                         ativo     BOOLEAN        NOT NULL DEFAULT TRUE
);