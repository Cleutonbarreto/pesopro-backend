CREATE TABLE tb_pesagem (

    id BIGSERIAL PRIMARY KEY,

    peso_bruto NUMERIC(12,3) NOT NULL,

    peso_liquido NUMERIC(12,3) NOT NULL,

    data_pesagem TIMESTAMP,

    id_producao BIGINT,

    id_produtos BIGINT,

    status VARCHAR(50),

    peso_bruto_total NUMERIC(12,3),

    peso_liquido_total NUMERIC(12,3),

    peso_tubete_total NUMERIC(12,3),

    CONSTRAINT fk_pesagem_producao
        FOREIGN KEY (id_producao)
        REFERENCES tb_producao(id),

    CONSTRAINT fk_pesagem_produtos
        FOREIGN KEY (id_produtos)
        REFERENCES tb_produtos(id)

);