package com.pesopro.app.controller;

import com.pesopro.app.dto.PesagemDTO;
import com.pesopro.app.entities.Producao;
import com.pesopro.app.services.PesagemService;
import com.pesopro.app.services.ProducaoService;
import com.pesopro.app.services.ProdutosService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

@RestController
@CrossOrigin(origins = "*")
@RequestMapping(value = "/pesagem")
public class PesagemController {


    @Autowired
    private PesagemService pesagemService;

    @Autowired
    private ProducaoService producaoService;

    @Autowired
    private ProdutosService produtosService;

    // Buscar todas as Pesagens
    @GetMapping
    public ResponseEntity<List<PesagemDTO>> getAllPesagens() {
        List<PesagemDTO> pesagem = pesagemService.findAll();
        return ResponseEntity.ok().body(pesagem);
    }

    // Criar Pesagem
    @PostMapping(value = "/salvar", consumes = "application/json", produces = "application/json")
    public ResponseEntity<PesagemDTO> createPesagem(@RequestBody PesagemDTO dto) {
        try {
            System.out.println("Requisição POST recebida: " + dto);
            System.out.println("Peso Bruto: " + dto.getPesoBruto());
            PesagemDTO createdPesagem = pesagemService.create(dto);
            return ResponseEntity.status(HttpStatus.CREATED).body(createdPesagem);
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().body(null);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(null);
        }
    }

    @PostMapping("/iniciar")
    public ResponseEntity<?> iniciar(@RequestBody PesagemDTO dto) {
        PesagemDTO criada = pesagemService.iniciarPesagem(dto);
        return ResponseEntity.ok(criada);
    }

    @GetMapping("/ativa")
    public ResponseEntity<?> getProducaoAtiva() {
        try {
            Producao producao = producaoService.buscarProducaoAtiva();

            Map<String, Object> resposta = new HashMap<>();
            resposta.put("idProducao", producao.getId());
            resposta.put("idProduto", producao.getProdutos() != null ? producao.getProdutos().getId() : null);

            return ResponseEntity.ok(resposta);
        } catch (RuntimeException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Nenhuma produção ativa encontrada.");
        }
    }


    @PutMapping("/atualizar/{id}")
    public ResponseEntity<PesagemDTO> atualizarPesagem(@PathVariable Long id, @RequestParam BigDecimal pesoBruto) {
        try {
            PesagemDTO pesagemAtualizada = pesagemService.atualizarPesagem(id, pesoBruto);
            return ResponseEntity.ok(pesagemAtualizada);
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().body(null);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(null);
        }
    }

    @PostMapping("/verificar")
    public ResponseEntity<?> verificarPesagem(@RequestBody PesagemDTO dto) {
        // apenas validação ou retorno dos dados para confirmar
        Map<String, Object> dados = new HashMap<>();
        dados.put("pesoBruto", dto.getPesoBruto());
        dados.put("produto", produtosService.buscarDescricao(dto.getProdutoId()));
        dados.put("mensagem", "Deseja confirmar esta pesagem?");
        return ResponseEntity.ok(dados);
    }

/*
    @GetMapping("/peso-atual")
    public ResponseEntity<?> getPesoAtual() {
        PesagemDTO pesagemDTO = pesagemService.buscarPesagemAtiva();

        if (pesagemDTO == null || pesagemDTO.getPesoBruto() == null) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body("Nenhuma pesagem ativa com peso disponível.");
        }

        return ResponseEntity.ok(pesagemDTO.getPesoBruto());
    }

 */
@GetMapping("/peso-atual")
public ResponseEntity<?> getPesoAtual() {
    Optional<PesagemDTO> pesagemAtiva = Optional.ofNullable(pesagemService.buscarPesagemAtiva());
    if (pesagemAtiva.isEmpty()) {
        return ResponseEntity.status(HttpStatus.NOT_FOUND)
                .body("Nenhuma pesagem ativa encontrada.");
    }
    return ResponseEntity.ok(pesagemAtiva.get().getPesoBruto());
}


}


