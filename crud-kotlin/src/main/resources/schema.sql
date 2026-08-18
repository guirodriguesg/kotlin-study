CREATE TABLE IF NOT EXISTS pedido
(
    id           VARCHAR(60)    PRIMARY KEY,
    nome_cliente VARCHAR(255)   NOT NULL,
    nome_produto VARCHAR(255)   NOT NULL,
    valor        DECIMAL(15, 2) NOT NULL,
    quantidade   INT            NOT NULL,
    status       VARCHAR(50)    NOT NULL,
    dt_criacao   TIMESTAMP      NOT NULL
);

ALTER TABLE pedido ADD CONSTRAINT chk_status
    CHECK (status IN ('PENDENTE', 'PROCESSANDO', 'CONCLUIDO', 'CANCELADO'));
COMMENT ON COLUMN pedido.status IS 'Status do pedido: Pendente, Processando, Concluido, Cancelado';