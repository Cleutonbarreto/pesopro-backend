package com.pesopro.app.entities;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.pesopro.app.converter.PesoTubeteConverter;
import com.pesopro.app.enums.PesoTubete;
import com.pesopro.app.enums.PrioridadeProducao;
import com.pesopro.app.enums.StatusProducao;
import jakarta.persistence.*;
import lombok.*;

import java.io.Serial;
import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDateTime;


@Entity
@Table(name = "tb_producao")
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@EqualsAndHashCode(of = "id")
public class Producao implements Serializable {

    @Serial
    private static final long SerialVersionUID=1L;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "produtos_id")
    private Produtos produtos;

    @Convert(converter = PesoTubeteConverter.class)
    @Column(name = "peso_tubete")
    private PesoTubete pesoTubete;

    private Integer container;

    private Integer quantidade;

    private String operador;

    @Enumerated(EnumType.STRING)
    private StatusProducao status;

    @Column(name = "data_producao")
    @JsonFormat(pattern = "yyyy-MM-dd'T'HH:mm:ss")
    private LocalDateTime dataProducao;

    @Column(name = "produtos_descricao", length = 255, nullable = false)
    private String produtoDescricao;

    @Column(name = "produtos_pesoFixo")
    private BigDecimal produtoPesoFixo;

    @Column(name = "produtos_micra", nullable = false)
    private Integer produtoMicra;

    @Column(name = "produtos_categoria")
    private String produtoCategoria;

    @Column(name = "data_producao_finalizada")
    @JsonFormat(pattern = "yyyy-MM-dd'T'HH:mm:ss")
    private LocalDateTime dataProducaoFinalizada ;

    @Enumerated(EnumType.STRING)
    private PrioridadeProducao prioridade;


    private BigDecimal pesoLiquido;

    private BigDecimal pesoBrutoTotal;

    private BigDecimal pesoLiquidoTotal;

    private BigDecimal pesoTubeteTotal;

}
