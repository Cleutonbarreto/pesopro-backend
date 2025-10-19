package com.pesopro.app.entities;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.pesopro.app.enums.StatusPesagem;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import lombok.*;

import java.io.Serial;
import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table(name = "tb_pesagem")
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@EqualsAndHashCode(of = "id")
public class Pesagem implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotNull
    private BigDecimal pesoBruto;

    @NotNull
    private BigDecimal pesoLiquido;

    @JsonFormat(pattern = "yyyy-MM-dd'T'HH:mm:ss.SSS'Z'")
    private LocalDateTime dataPesagem;

    @ManyToOne
    @JoinColumn(name = "id_producao")
    private Producao producao;

    @ManyToOne
    @JoinColumn(name = "id_produtos")
    private Produtos produtos;

    @Enumerated(EnumType.STRING)
    private StatusPesagem status;

    private BigDecimal pesoBrutoTotal;

    private BigDecimal pesoLiquidoTotal;

    private BigDecimal pesoTubeteTotal;
}
