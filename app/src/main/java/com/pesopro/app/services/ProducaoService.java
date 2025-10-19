package com.pesopro.app.services;

import com.pesopro.app.dto.ProducaoDTO;
import com.pesopro.app.entities.Producao;
import com.pesopro.app.entities.Produtos;
import com.pesopro.app.enums.StatusProducao;
import com.pesopro.app.mapper.ProducaoMapper;
import com.pesopro.app.repositories.ProducaoRepository;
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

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class ProducaoService {
    private static final Logger log = LoggerFactory.getLogger(ProducaoService.class);

    @Autowired
    private ProducaoRepository producaoRepository;

    @Autowired
    private ProdutosRepository produtosRepository;

    @Autowired
    private ProducaoMapper producaoMapper;

    public ProducaoService(ProducaoMapper producaoMapper) {
        this.producaoMapper = producaoMapper;
    }

    // Buscar todos os Registros
    @Transactional
    public List<ProducaoDTO> findAll() {
        try {
            log.info("Buscando todos os registros de produção...");
            List<Producao> list = producaoRepository.findAll();
            log.info("Busca concluída com sucesso.");
            return list.stream().map(producaoMapper::toDto).collect(Collectors.toList());
        } catch (Exception e) {
            log.error("Erro ao acessar o banco de dados:", e);
            throw new DatabaseException("Falha na conexão com o banco de dados. O banco pode não estar ativo.", e);
        }
    }

    // Buscar registros por Id
    @Transactional(readOnly = true)
    public ProducaoDTO findById(Long id) {
        log.info("Buscando Produção com ID: " + id);
        Optional<Producao> producao = producaoRepository.findById(id);
        Producao entity = producao.orElseThrow(() -> new ResourceNotFoundException("Produção com ID " + id + " não encontrado. "));
        log.info("Produção encontrado: " + entity);
        return producaoMapper.toDto(entity);
    }


    //Criar Produção
    @Transactional
    public ProducaoDTO create(ProducaoDTO dto) {
        log.debug("Recebendo DTO: {}", dto);
        log.debug("Produto ID recebido: {}", dto.getProdutosId());

        if (dto.getProdutosId() == null) {
            throw new IllegalArgumentException("O ID do produto não pode ser nulo!");
        }

        // Buscar o produto no banco de dados
        Produtos produto = produtosRepository.findById(dto.getProdutosId())
                .orElseThrow(() -> new RuntimeException("Produto não encontrado"));

        // Converter DTO para Entidade
        Producao producao = producaoMapper.toEntity(dto);

        // Definir os valores corretamente
        producao.setProdutos(produto);

        producao.setProdutoDescricao(produto.getDescricao());
        producao.setProdutoMicra(produto.getMicra());
        producao.setPrioridade(dto.getPrioridade());

        // Salvar no banco de dados
        producao = producaoRepository.save(producao);

        log.info("Produção salva com sucesso. ID: {}", producao.getId());

        // Converter para DTO e retornar
        return producaoMapper.toDto(producao);
    }

    @Transactional
    public ProducaoDTO update(Long id, ProducaoDTO dto) {
        // Verifica se o ID no caminho e no corpo da requisição são iguais
        if (!id.equals(dto.getId())) {
            throw new IllegalArgumentException("ID no caminho e no corpo da requisição não correspondem");
        }

        // Busca a entidade existente no banco de dados
        Producao entity = producaoRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Id não encontrado: " + id));

        // Verificar se o campo produtoMicra está presente no DTO
        System.out.println("Valor de produtoMicra no DTO: " + dto.getProdutoMicra());

        // Verifica se produtoMicra é nulo e lança uma exceção ou define valor padrão
        if (dto.getProdutoMicra() == null) {
            throw new IllegalArgumentException("O campo 'produtoMicra' não pode ser nulo.");
        }

        // Mapeia o DTO para a entidade
        entity = producaoMapper.toEntity(dto);

        // Verificar se o campo produtoMicra foi corretamente mapeado para a entidade
        System.out.println("Valor de produtoMicra no entity: " + entity.getProdutos().getMicra());

        // Salva a entidade no repositório
        entity = producaoRepository.save(entity);

        // Retorna o DTO atualizado
        return producaoMapper.toDto(entity);
    }



    // Deleta produção por ID
    public void delete(Long id) {
        producaoRepository.findById(id)
                .ifPresentOrElse(producaoRepository::delete, () -> {
                    throw new ResourceNotFoundException("Produção com ID " + id + "não encontrado.");
        });
    }

    // Busca produção ativa
    public Producao buscarProducaoAtiva() {
        return producaoRepository.findFirstByStatusOrderByDataProducaoDesc(StatusProducao.PRODUZINDO)
                .orElseThrow(() -> new RuntimeException("Nenhuma produção ativa encontrada."));
    }

    // Busca produção por periodo
    public List<ProducaoDTO> buscarPorPeriodo(LocalDate inicio, LocalDate fim) {
        if (inicio != null && fim != null) {
            return producaoRepository.findByDataProducaoBetween(inicio.atStartOfDay(), fim.atTime(23, 59, 59))
                    .stream().map(ProducaoDTO::new).collect(Collectors.toList());
        } else {
            return producaoRepository.findAll()
                    .stream().map(ProducaoDTO::new).collect(Collectors.toList());
        }
    }
}
