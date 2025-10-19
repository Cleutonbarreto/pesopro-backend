package com.pesopro.app.mapper;

import com.pesopro.app.dto.ProdutosDTO;
import com.pesopro.app.entities.Produtos;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface ProdutosMapper {

    ProdutosDTO toDto(Produtos produtos);

    Produtos toEntity(ProdutosDTO produtosDTO);

}
