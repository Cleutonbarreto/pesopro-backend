package com.pesopro.app.controller;

import com.pesopro.app.dto.ProdutosDTO;
import com.pesopro.app.entities.Produtos;
import com.pesopro.app.mapper.ProdutosMapper;
import com.pesopro.app.services.ProdutosService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@CrossOrigin(origins = "frontend.url")
@RequestMapping(value = "/produtos")
public class ProdutosController {

    private final ProdutosMapper mapper;

    public ProdutosController(ProdutosMapper mapper) {
        this.mapper = mapper;
        this.produtosService = produtosService;
    }

    @Autowired
    private ProdutosService produtosService;


    // Buscar todos os registros
    @GetMapping
    public ResponseEntity<List<ProdutosDTO>> getAllProducts() {
        List<ProdutosDTO> produtos = produtosService.findAll();
        return ResponseEntity.ok(produtos);
    }


   //Buscar Produtos por Descrição
    @GetMapping(value = "/buscar")
    public ResponseEntity<List<ProdutosDTO>> searchProducts(@RequestBody String descricao) {
        List<ProdutosDTO> produtos = produtosService.searchByDescricao(descricao);
        return ResponseEntity.ok(produtos);
    }


    // Buscar registro por Id
    @GetMapping(value = "/{id}")
    public ResponseEntity<ProdutosDTO> findById(@PathVariable Long id) {
        ProdutosDTO dto = produtosService.findById(id);
        return ResponseEntity.ok().body(dto);
    }


    // Salvar Produtos
    @PostMapping(value = "/salvar")
    public ResponseEntity<ProdutosDTO> createProducts(@RequestBody ProdutosDTO dto) {
        Produtos produtosDto = mapper.toEntity(dto);
        ProdutosDTO createdProducts = produtosService.create(dto);
        return ResponseEntity.status(HttpStatus.CREATED).body(createdProducts);
    }

    // Alterar registro
    @PutMapping(value = "/{id}")
    public ResponseEntity<ProdutosDTO> update(@PathVariable Long id, @RequestBody ProdutosDTO dto) {
        dto = produtosService.update(id, dto);
        return ResponseEntity.ok().body(dto);
    }

    // Deletar registro
    @DeleteMapping(value = "/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        produtosService.delete(id);
        return ResponseEntity.noContent().build();
    }
}
