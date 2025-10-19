package com.pesopro.app.dto;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.pesopro.app.entities.Producao;
import com.pesopro.app.entities.Produtos;
import com.pesopro.app.enums.PesoTubete;
import com.pesopro.app.enums.PrioridadeProducao;
import com.pesopro.app.enums.StatusProducao;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.io.Serial;
import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDateTime;


public class ProducaoDTO {


    private Long id;

    private PesoTubete pesoTubete;

    private Integer container;

    private Integer quantidade;

    private String operador;

    private StatusProducao status;

    @JsonFormat(pattern = "yyyy-MM-dd'T'HH:mm:ss")
    private LocalDateTime dataProducao;

    @NotNull(message = "O ID do produto não pode ser nulo")
    private Long produtosId;

    private String produtoDescricao;

    private BigDecimal produtoPesoFixo;

    private Integer produtoMicra;

    private String produtoCategoria;

    @JsonFormat(pattern = "yyyy-MM-dd'T'HH:mm:ss")
    private LocalDateTime dataProducaoFinalizada;

    private PrioridadeProducao prioridade;

    private BigDecimal pesoBrutoTotal;

    private BigDecimal pesoLiquidoTotal;

    private BigDecimal pesoTubeteTotal;

    public ProducaoDTO() {
    }

    public ProducaoDTO(Long id,
                       Produtos produtos,
                       PesoTubete pesoTubete,
                       Integer container,
                       Integer quantidade,
                       String operador,
                       StatusProducao status,
                       LocalDateTime dataProducao,
                       Long produtosId,
                       String produtoDescricao,
                       BigDecimal produtoPesoFixo,
                       Integer produtoMicra,
                       String produtoCategoria,
                       LocalDateTime dataProducaoFinalizada,
                       PrioridadeProducao prioridade,
                       BigDecimal pesoBrutoTotal,
                       BigDecimal pesoLiquidoTotal,
                       BigDecimal pesoTubeteTotal
    ) {
        this.id = id;
        this.pesoTubete = pesoTubete;
        this.container = container;
        this.quantidade = quantidade;
        this.operador = operador;
        this.status = status;
        this.dataProducao = dataProducao;
        this.produtosId = produtosId;
        this.produtoDescricao = produtoDescricao;
        this.produtoPesoFixo = produtoPesoFixo;
        this.produtoMicra = produtoMicra;
        this.produtoCategoria = produtoCategoria;
        this.dataProducaoFinalizada = dataProducaoFinalizada;
        this.prioridade = prioridade;
        this.pesoBrutoTotal = pesoBrutoTotal;
        this.pesoLiquidoTotal = pesoLiquidoTotal;
        this.pesoTubeteTotal = pesoTubeteTotal;

    }

    public ProducaoDTO(Producao entity) {
        this.id = entity.getId();
        this.pesoTubete = entity.getPesoTubete();
        this.container = entity.getContainer();
        this.quantidade = entity.getQuantidade();
        this.operador = entity.getOperador();
        this.status = entity.getStatus();
        this.dataProducao = entity.getDataProducao();
        this.dataProducaoFinalizada = entity.getDataProducaoFinalizada();
        this.pesoBrutoTotal = entity.getPesoBrutoTotal();
        this.pesoLiquidoTotal = entity.getPesoLiquidoTotal();
        this.pesoTubeteTotal = entity.getPesoTubeteTotal();

        // Adicionando log para verificar o valor da prioridade antes de atribuir
        System.out.println("Prioridade recebida do entity: " + entity.getPrioridade());

        this.prioridade = entity.getPrioridade();

        // Preenche os campos do produto a partir da entidade Produto associada
        if (entity.getProdutos() != null) {
            this.produtosId = entity.getProdutos().getId();
            this.produtoDescricao = entity.getProdutos().getDescricao();
            this.produtoPesoFixo = entity.getProdutoPesoFixo();
            this.produtoMicra = entity.getProdutos().getMicra();
            this.produtoCategoria = entity.getProdutos().getCategoria();
        }
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public PesoTubete getPesoTubete() {
        return pesoTubete;
    }

    public void setPesoTubete(PesoTubete pesoTubete) {
        this.pesoTubete = pesoTubete;
    }

    public Integer getContainer() {
        return container;
    }

    public void setContainer(Integer container) {
        this.container = container;
    }

    public Integer getQuantidade() {
        return quantidade;
    }

    public void setQuantidade(Integer quantidade) {
        this.quantidade = quantidade;
    }

    public String getOperador() {
        return operador;
    }

    public void setOperador(String operador) {
        this.operador = operador;
    }

    public StatusProducao getStatus() {
        return status;
    }

    public void setStatus (StatusProducao status) {
        this.status = status;

        if (status == StatusProducao.FINALIZADO) {
            this.dataProducaoFinalizada = LocalDateTime.now();
        } else {
            this.dataProducaoFinalizada = null;
        }
    }

    public LocalDateTime getDataProducao() {
        return dataProducao;
    }

    public void setDataProducao(LocalDateTime dataProducao) {
        this.dataProducao = dataProducao;
    }


    public Long getProdutosId() {
        return produtosId;
    }

    public void setProdutosId(Long produtosId) {
        this.produtosId = produtosId;
    }

    public String getProdutoDescricao() {
        return produtoDescricao;
    }

    public BigDecimal getProdutoPesoFixo() {
        return produtoPesoFixo;
    }

    public void setProdutoPesoFixo(BigDecimal produtoPesoFixo) {
        this.produtoPesoFixo = produtoPesoFixo;
    }

    public void setProdutoDescricao(String produtoDescricao) {
        this.produtoDescricao = produtoDescricao;
    }

    public Integer getProdutoMicra() {
        return produtoMicra;
    }

    public void setProdutoMicra(Integer produtoMicra) {
        this.produtoMicra = produtoMicra;
    }

    public String getProdutoCategoria() {
        return produtoCategoria;
    }

    public void setProdutoCategoria(String produtoCategoria) {
        this.produtoCategoria = produtoCategoria;
    }

    public LocalDateTime getDataProducaoFinalizada() {
        return dataProducaoFinalizada;
    }

    public void setDataProducaoFinalizada(LocalDateTime dataProducaoFinalizada) {
        this.dataProducaoFinalizada = dataProducaoFinalizada;
    }

    public PrioridadeProducao getPrioridade() {
        return prioridade;
    }

    public void setPrioridade (PrioridadeProducao prioridade) {
        this.prioridade = prioridade;
    }

    public BigDecimal getPesoBrutoTotal() {
        return pesoBrutoTotal;
    }

    public void setPesoBrutoTotal(BigDecimal pesoBrutoTotal) {
        this.pesoBrutoTotal = pesoBrutoTotal;
    }

    public BigDecimal getPesoLiquidoTotal() {
        return pesoLiquidoTotal;
    }

    public void setPesoLiquidoTotal(BigDecimal pesoLiquidoTotal) {
        this.pesoLiquidoTotal = pesoLiquidoTotal;
    }

    public BigDecimal getPesoTubeteTotal() {
        return pesoTubeteTotal;
    }

    public void setPesoTubeteTotal(BigDecimal pesoTubeteTotal) {
        this.pesoTubeteTotal = pesoTubeteTotal;
    }
}
