package com.pesopro.app.services;

import com.pesopro.app.dto.PesagemDTO;
import com.pesopro.app.entities.Pesagem;
import com.pesopro.app.entities.Producao;
import com.pesopro.app.entities.Produtos;
import com.pesopro.app.enums.PesoTubete;
import com.pesopro.app.enums.StatusPesagem;
import com.pesopro.app.mapper.PesagemMapper;
import com.pesopro.app.repositories.PesagemRepository;
import com.pesopro.app.repositories.ProducaoRepository;
import com.pesopro.app.repositories.ProdutosRepository;
import com.pesopro.app.exceptions.DatabaseException;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataAccessException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class PesagemService {
    private static final Logger log = LoggerFactory.getLogger(PesagemService.class);

    @Autowired
    private PesagemRepository pesagemRepository;

    @Autowired
    private ProducaoRepository producaoRepository;

    @Autowired
    private ProdutosRepository produtosRepository;

    @Autowired
    private PesagemMapper pesagemMapper;



    @Transactional(readOnly = true)
    public List<PesagemDTO> findAll() {
        try {
            List<Pesagem> list = pesagemRepository.findByStatusNot(StatusPesagem.FINALIZADA);
            log.info("Consulta realizada com sucesso. {} registros encontrados com status diferente de FINALIZADO.", list.size());
            return list.stream().map(pesagemMapper::toDto).collect(Collectors.toList());
        } catch (DataAccessException e) {
            log.error("Erro ao acessar o banco de dados: ", e);
            throw new DatabaseException("Falha na conexão com o banco de dados. O banco pode não estar ativo.", e);
        } catch (Exception e) {
            log.error("Erro inesperado: ", e);
            throw new DatabaseException("Erro inesperado ao acessar o banco de dados. ", e);
        }
    }

    @Transactional
    public PesagemDTO iniciarPesagem(PesagemDTO dto) {
        try {
            Producao producao = producaoRepository.findById(dto.getProducaoId())
                    .orElseThrow(() -> new IllegalArgumentException("Produção não encontrada"));

            Produtos produtos = produtosRepository.findById(dto.getProdutoId())
                    .orElseThrow(() -> new IllegalArgumentException("Produto não encontrado"));

            Pesagem pesagem = new Pesagem();
            pesagem.setProducao(producao);
            pesagem.setProdutos(produtos);
            pesagem.setDataPesagem(LocalDateTime.now());

            pesagem = pesagemRepository.save(pesagem);
            log.warn("💾 [SALVAR] Método: iniciarPesagem() -> Pesagem salva com ID={}, PesoBruto={}, Status={}",
                    pesagem.getId(), pesagem.getPesoBruto(), pesagem.getStatus());

            return pesagemMapper.toDto(pesagem);
        } catch (DataAccessException e) {
            log.error("Erro ao acessar o banco de dados: ", e);
            throw new DatabaseException("Falha na conexão com o banco de dados.", e);
        } catch (Exception e) {
            log.error("Erro inesperado: ", e);
            throw new DatabaseException("Erro inesperado ao acessar o banco de dados.", e);
        }
    }

    public PesagemDTO atualizarPesagem(Long id, BigDecimal pesoBruto) {
        Pesagem pesagem = pesagemRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Pesagem não encontrada"));

        pesagem.setPesoBruto(pesoBruto);

        // Certifique-se de que o valor do peso do tubete não seja nulo
        BigDecimal pesoTubete = pesagem.getProducao().getPesoTubete() != null ?
                pesagem.getProducao().getPesoTubete().getValor() : BigDecimal.ZERO;

        pesagem.setPesoLiquido(pesoBruto.subtract(pesoTubete));

        pesagem = pesagemRepository.save(pesagem);
        log.warn("💾 [SALVAR] Método: atualizarPesagem() -> Pesagem atualizada ID={}, PesoBruto={}, PesoLiquido={}",
                pesagem.getId(), pesagem.getPesoBruto(), pesagem.getPesoLiquido());
        return new PesagemDTO(pesagem);
    }


    @Transactional
    public PesagemDTO create(PesagemDTO dto) {
        log.info("Iniciando criação de nova pesagem...");

        if (dto.getPesoBruto() == null || dto.getPesoBruto().compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException("Peso bruto não pode ser zero ou negativo.");
        }

        // Busca a produção e o produto com base nos IDs
        Producao producao = producaoRepository.findById(dto.getProducaoId())
                .orElseThrow(() -> new IllegalArgumentException("Produção não encontrada"));
        Produtos produto = produtosRepository.findById(dto.getProdutoId())
                .orElseThrow(() -> new IllegalArgumentException("Produto não encontrado"));

        // Calcula peso líquido
        PesoTubete pesoTubete = producao.getPesoTubete();
        if (pesoTubete == null) {
            throw new IllegalArgumentException("Peso do Tubete não encontrado na produção");
        }

        BigDecimal pesoLiquido = calcularPesoLiquido(dto.getPesoBruto(), pesoTubete);
        dto.setPesoLiquido(pesoLiquido);
        dto.setProducao(producao);
        dto.setProdutos(produto);

        // Mapeia e salva a pesagem
        Pesagem pesagem = pesagemMapper.toEntity(dto);
        pesagem.setDataPesagem(LocalDateTime.now());
        pesagem.setStatus(StatusPesagem.PRODUZINDO); // Ou outro valor se desejar

        pesagem = pesagemRepository.save(pesagem);
        log.warn("💾 [SALVAR] Método: create() -> Pesagem salva com ID={}, PesoBruto={}, Status={}",
                pesagem.getId(), pesagem.getPesoBruto(), pesagem.getStatus());

        // ⚠️ Verifica quantas pesagens existem para essa produção
        int totalPesagens = pesagemRepository.countByProducaoId(producao.getId());

        if (totalPesagens == producao.getQuantidade()) {
            // 🎯 Produção finalizada: calcular totais
            List<Pesagem> pesagens = pesagemRepository.findByProducaoId(producao.getId());

            BigDecimal totalBruto = pesagens.stream()
                    .map(Pesagem::getPesoBruto)
                    .reduce(BigDecimal.ZERO, BigDecimal::add);

            BigDecimal totalTubete = pesoTubete.getValor().multiply(BigDecimal.valueOf(totalPesagens));
            BigDecimal totalLiquido = totalBruto.subtract(totalTubete);

            // Atualiza cada pesagem com os totais e status FINALIZADO
            pesagens.forEach(p -> {
                p.setPesoBrutoTotal(totalBruto);
                p.setPesoTubeteTotal(totalTubete);
                p.setPesoLiquidoTotal(totalLiquido);
                p.setStatus(StatusPesagem.FINALIZADA);
            });

            pesagemRepository.saveAll(pesagens);

            // Atualiza a produção (se quiser marcar como finalizada)
            producao.setDataProducaoFinalizada(LocalDateTime.now());
            producaoRepository.save(producao);

            log.info("Produção {} finalizada. {} pesagens registradas.", producao.getId(), totalPesagens);
        }

        return pesagemMapper.toDto(pesagem);
    }

    private BigDecimal calcularPesoLiquido(BigDecimal pesoBruto, PesoTubete pesoTubete) {
        if (pesoTubete == null) {
            throw new IllegalArgumentException("Peso do Tubete não encontrado na produção");
        }
        BigDecimal pesoTubeteValor = pesoTubete.getValor();
        BigDecimal pesoLiquido = pesoBruto.subtract(pesoTubeteValor);

        if (pesoLiquido.compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException("O peso líquido não pode ser negativo.");
        }

        return pesoLiquido;
    }

    public PesagemDTO buscarPesagemAtiva() {
        return pesagemRepository.findFirstByStatus(StatusPesagem.FINALIZADA)
                .map(pesagem -> pesagemMapper.toDto(pesagem))
                .orElseThrow(() -> new RuntimeException("Nenhuma pesagem ativa encontrada."));
    }


}




