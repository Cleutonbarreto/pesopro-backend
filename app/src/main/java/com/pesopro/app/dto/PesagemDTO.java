package com.pesopro.app.dto;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.pesopro.app.entities.Pesagem;
import com.pesopro.app.entities.Producao;
import com.pesopro.app.entities.Produtos;
import com.pesopro.app.enums.PesoTubete;
import com.pesopro.app.enums.StatusPesagem;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

import java.math.BigDecimal;
import java.time.LocalDateTime;


public class PesagemDTO {

    private Long id;


    private BigDecimal pesoBruto;


    private BigDecimal pesoLiquido;

    @JsonFormat(pattern = "yyyy-MM-dd'T'HH:mm:ss.SSS'Z'")
    private LocalDateTime dataPesagem;

    private String produtoDescricao;

    private Long produtoId;

    private Long producaoId;

    private PesoTubete pesoTubete;

    private Producao producao;

    private Produtos produtos;

    private StatusPesagem status;

    private BigDecimal pesoBrutoTotal;

    private BigDecimal pesoLiquidoTotal;

    private BigDecimal pesoTubeteTotal;

    public PesagemDTO() {
    }

    public PesagemDTO(Long id,
                      BigDecimal pesoBruto,
                      BigDecimal pesoLiquido,
                      LocalDateTime dataPesagem,
                      Long produtoId,
                      String produtoDescricao,
                      Long producaoId,
                      PesoTubete pesoTubete,
                      Producao producao,
                      Produtos produtos,
                      StatusPesagem status,
                      BigDecimal pesoBrutoTotal,
                      BigDecimal pesoLiquidoTotal,
                      BigDecimal pesoTubeteTotal
    ) {
        this.id = id;
        this.pesoBruto = pesoBruto;
        this.pesoLiquido = pesoLiquido;
        this.dataPesagem = dataPesagem;
        this.produtoId = produtoId;
        this.produtoDescricao = produtoDescricao;
        this.producaoId = producaoId;
        this.pesoTubete = pesoTubete;
        this.producao = producao;
        this.produtos = produtos;
        this.status = status;
        this.pesoBrutoTotal = pesoBrutoTotal;
        this.pesoLiquidoTotal = pesoLiquidoTotal;
        this.pesoTubeteTotal = pesoTubeteTotal;
    }

    public PesagemDTO(Pesagem entity) {
        this.id = entity.getId();
        this.pesoBruto = entity.getPesoBruto();
        this.pesoLiquido = entity.getPesoLiquido();
        this.dataPesagem = entity.getDataPesagem();
        this.producao = entity.getProducao();
        this.produtos = entity.getProdutos();
        this.status = entity.getStatus();
        this.pesoBrutoTotal = entity.getPesoBrutoTotal();
        this.pesoLiquidoTotal = entity.getPesoLiquidoTotal();
        this.pesoTubeteTotal = entity.getPesoTubeteTotal();

        if (entity.getProdutos() != null) {
            this.produtoId = entity.getProdutos().getId();
            this.produtoDescricao = entity.getProdutos().getDescricao();
        }

        if (entity.getProducao() != null) {
            this.producaoId = entity.getProducao().getId();
            this.pesoTubete = entity.getProducao().getPesoTubete();
        }
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public BigDecimal getPesoBruto() {
        return pesoBruto;
    }

    public void setPesoBruto(BigDecimal pesoBruto) {
        this.pesoBruto = pesoBruto;
    }

    public BigDecimal getPesoLiquido() {
        return pesoLiquido;
    }

    public void setPesoLiquido(BigDecimal pesoLiquido) {
        this.pesoLiquido = pesoLiquido;
    }

    public LocalDateTime getDataPesagem() {
        return dataPesagem;
    }

    public void setDataPesagem(LocalDateTime dataPesagem) {
        this.dataPesagem = dataPesagem;
    }

    public Long getProdutoId() {
        return produtoId;
    }

    public void setProdutoId(Long produtoId) {
        this.produtoId = produtoId;
    }

    public String getProdutoDescricao() {
        return produtoDescricao;
    }

    public void setProdutoDescricao(String produtoDescricao) {
        this.produtoDescricao = produtoDescricao;
    }

    public Long getProducaoId() {
        return producaoId;
    }

    public void setProducaoId(Long producaoId) {
        this.producaoId = producaoId;
    }

    public PesoTubete getPesoTubete() {
        return pesoTubete;
    }

    public void setPesoTubete(PesoTubete pesoTubete) {
        this.pesoTubete = pesoTubete;
    }

    public Producao getProducao() {
        return producao;
    }

    public void setProducao(Producao producao) {
        this.producao = producao;
    }

    public Produtos getProdutos() {
        return produtos;
    }

    public void setProdutos(Produtos produtos) {
        this.produtos = produtos;
    }

    public StatusPesagem getStatus() {
        return status;
    }

    public void setStatus(StatusPesagem status) {
        this.status = status;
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


