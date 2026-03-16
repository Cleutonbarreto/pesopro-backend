CREATE TABLE tb_producao (

    id BIGSERIAL PRIMARY KEY,

    produtos_id BIGINT,

    peso_tubete VARCHAR(50),

    container INTEGER,

    quantidade INTEGER,

    operador VARCHAR(150),

    status VARCHAR(50),

    data_producao TIMESTAMP,

    produtos_descricao VARCHAR(255) NOT NULL,

    produtos_peso_fixo NUMERIC(10,3),

    produtos_micra INTEGER NOT NULL,

    produtos_categoria VARCHAR(100),

    data_producao_finalizada TIMESTAMP,

    prioridade VARCHAR(50),

    peso_liquido NUMERIC(12,3),

    peso_bruto_total NUMERIC(12,3),

    peso_liquido_total NUMERIC(12,3),

    peso_tubete_total NUMERIC(12,3),

    CONSTRAINT fk_producao_produtos
        FOREIGN KEY (produtos_id)
        REFERENCES tb_produtos(id)

);