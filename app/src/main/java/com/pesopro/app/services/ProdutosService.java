package com.pesopro.app.services;

import com.pesopro.app.dto.ProdutosDTO;
import com.pesopro.app.entities.Produtos;
import com.pesopro.app.mapper.ProdutosMapper;
import com.pesopro.app.repositories.ProdutosRepository;
import com.pesopro.app.services.exceptions.DatabaseException;
import com.pesopro.app.services.exceptions.ResourceNotFoundException;
import jakarta.persistence.EntityNotFoundException;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataAccessException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class ProdutosService {
    private static final Logger log = LoggerFactory.getLogger(ProdutosService.class);

    @Autowired
    private ProdutosRepository produtosRepository;

    @Autowired
    private ProdutosMapper produtosMapper;

    public ProdutosService(ProdutosMapper produtosMapper) { this.produtosMapper = produtosMapper;}

    // Buscar todos os Produtos
    @Transactional(readOnly = true)
    public List<ProdutosDTO> findAll() {
        try {
            List<Produtos> list = produtosRepository.findAll();
            return list.stream().map(produtosMapper::toDto).collect(Collectors.toList());
        } catch (DataAccessException e) {
            log.error("Erro ao acessar o banco de dados: ", e);
            throw new DatabaseException("Erro inesperado ao acessar o banco de dados. O banco pode não estar ativo.", e);
        } catch (Exception e) {
            log.error("Erro inesperado: ", e);
            throw new DatabaseException("Erro inesperado ao acessar o banco de dados", e);
        }
    }

    // Buscar registro por Id
    @Transactional(readOnly = true)
    public ProdutosDTO findById(Long id) {
    log.info("Buscando Produtos: " + id);
    Optional<Produtos> produtos = produtosRepository.findById(id);
    Produtos entity = produtos.orElseThrow(() -> new ResourceNotFoundException("Prudutos com ID " + id + " não encontrado."));
    log.info("Produtos encontrado: " + entity);
    return produtosMapper.toDto(entity);
    }


    // Criar Produto
    @Transactional
    public ProdutosDTO create(ProdutosDTO dto) {
        Produtos produtos = produtosMapper.toEntity(dto);
        produtos = produtosRepository.save(produtos);
        return produtosMapper.toDto(produtos);
    }

    //Buscar por Descrição
    @Transactional(readOnly = true)
    public List<ProdutosDTO> searchByDescricao(String descricao) {
        List<Produtos> list = produtosRepository.findByDescricaoContainingIgnoreCase(descricao);
        return list.stream().map(produtosMapper::toDto).collect(Collectors.toList());
    }

    // Alterar Produto
    @Transactional
    public ProdutosDTO update(Long id, ProdutosDTO dto) {
        if (id.equals(dto.getId())) {
            throw new IllegalArgumentException("ID no caminho e no corpo da requisição não correspondem.");
        }

        Produtos entity = produtosRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Id not found: " + id));

        entity = produtosMapper.toEntity(dto);

        entity = produtosRepository.save(entity);
        return produtosMapper.toDto(entity);
    }

    public void delete(Long id) {
        produtosRepository.findById(id)
                .ifPresentOrElse(produtosRepository::delete, () -> {
                    throw new ResourceNotFoundException("Agendamento com ID " + id + " não encontrado.");
                });
    }

    public String buscarDescricao(Long id) {
        return produtosRepository.findById(id)
                .map(Produtos::getDescricao) // ou getNome, conforme o atributo
                .orElse("Produto não encontrado");
    }



}
