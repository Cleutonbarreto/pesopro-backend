package com.pesopro.app.mapper;

import com.pesopro.app.dto.PesagemDTO;
import com.pesopro.app.entities.Pesagem;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface PesagemMapper {

    @Mapping(source = "produtos.id", target = "produtoId")
    @Mapping(source = "produtos.descricao", target = "produtoDescricao")
    PesagemDTO toDto(Pesagem pesagem);

    @Mapping(source = "produtoId", target = "produtos.id")
    @Mapping(source = "produtoDescricao", target = "produtos.descricao")
    Pesagem toEntity(PesagemDTO pesagemDTO);
}
