package com.pesopro.app.mapper;

import com.pesopro.app.dto.ProducaoDTO;
import com.pesopro.app.entities.Producao;
import com.pesopro.app.entities.Produtos;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface ProducaoMapper {

    // Mapeia a entidade Producao para o DTO ProducaoDTO
    @Mapping(source = "produtos.id", target = "produtosId")
    @Mapping(source = "produtos.descricao", target = "produtoDescricao")
    @Mapping(source = "produtos.micra", target = "produtoMicra")
    @Mapping(source = "produtos.categoria", target = "produtoCategoria")
    @Mapping(source = "prioridade", target = "prioridade")
    ProducaoDTO toDto(Producao producao);

    // Mapeia o DTO ProducaoDTO para a entidade Producao
    @Mapping(source = "produtosId", target = "produtos.id")
    @Mapping(source = "produtoDescricao", target = "produtos.descricao")
    @Mapping(source = "produtoMicra", target = "produtos.micra")
    @Mapping(source = "produtoCategoria", target = "produtos.categoria")
    @Mapping(source = "prioridade", target = "prioridade")
    Producao toEntity(ProducaoDTO producaoDTO);

    // Mapeamento adicional para criar um objeto Produtos apenas com ID
    default Produtos mapProdutos(Long id,String descricao, Integer micra, String categoria) {
        if (id == null) {
            return null;
        }
        Produtos produto = new Produtos();
        produto.setId(id);
        produto.setDescricao(descricao);
        produto.setMicra(micra);
        produto.setCategoria(categoria);
        return produto;
    }
}
