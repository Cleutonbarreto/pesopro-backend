package com.pesopro.app.dto;


import jakarta.persistence.Column;

import java.math.BigDecimal;
import java.time.LocalDate;


public class ProdutosDTO  {

    private Long id;

    private String descricao;

    private BigDecimal pesoFixo;

    private String undVenda;

    private Integer micra;

    private String categoria;

    private LocalDate dataCadastro;

    public ProdutosDTO() {
    }

    public ProdutosDTO(Long id, String descricao,BigDecimal pesoFixo, String undVenda, Integer micra, String categoria, LocalDate dataCadastro) {
        this.id = id;
        this.descricao = descricao;
        this.pesoFixo = pesoFixo;
        this.undVenda = undVenda;
        this.micra = micra;
        this.categoria = categoria;
        this.dataCadastro = dataCadastro;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getDescricao() {
        return descricao;
    }

    public BigDecimal getPesoFixo() {
        return pesoFixo;
    }

    public void setPesoFixo(BigDecimal pesoFixo) {
        this.pesoFixo = pesoFixo;
    }

    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }

    public String getUndVenda() {
        return undVenda;
    }

    public void setUndVenda(String undVenda) {
        this.undVenda = undVenda;
    }

    public Integer getMicra() {
        return micra;
    }

    public void setMicra(Integer micra) {
        this.micra = micra;
    }

    public String getCategoria() {
        return categoria;
    }

    public void setCategoria(String categoria) {
        this.categoria = categoria;
    }

    public LocalDate getDataCadastro() {
        return dataCadastro;
    }

    public void setDataCadastro(LocalDate dataCadastro) {
        this.dataCadastro = dataCadastro;
    }

}

