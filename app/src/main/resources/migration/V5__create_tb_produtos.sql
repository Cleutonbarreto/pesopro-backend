CREATE TABLE tb_produtos (

    id BIGSERIAL PRIMARY KEY,

    descricao VARCHAR(255),

    peso_fixo NUMERIC(10,3),

    und_venda VARCHAR(50),

    micra INTEGER,

    categoria VARCHAR(100),

    data_cadastro DATE

);