package com.pesopro.app.controller;

import com.pesopro.app.dto.ProducaoDTO;
import com.pesopro.app.services.ProducaoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@CrossOrigin(origins = "frontend.url")
@RequestMapping(value = "/producao")
public class ProducaoController {

    @Autowired
    private ProducaoService producaoService;

    //Buscar Todos os registros
    @GetMapping
    public ResponseEntity<List<ProducaoDTO>> getAllProducao() {
        List<ProducaoDTO> producao = producaoService.findAll();
        return ResponseEntity.ok().body(producao);
    }

    // Busca registro por Id
    @GetMapping(value = "/{id}")
    public ResponseEntity<ProducaoDTO> findById(@PathVariable Long id) {
        ProducaoDTO dto = producaoService.findById(id);
        return ResponseEntity.ok().body(dto);
    }

    // Criar Produção
    @PostMapping(value = "/salvar")
    public ResponseEntity<ProducaoDTO> createProducao(@RequestBody ProducaoDTO dto) {
        ProducaoDTO createdProducao = producaoService.create(dto);
        return ResponseEntity.status(HttpStatus.CREATED).body(createdProducao);
    }

    //Altera registro
    @PutMapping(value = "/{id}")
    public ResponseEntity<ProducaoDTO> update(@PathVariable Long id, @RequestBody ProducaoDTO dto) {
        dto = producaoService.update(id,dto);
        return ResponseEntity.ok().body(dto);
    }

    @DeleteMapping(value = "/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        producaoService.delete(id);
        return ResponseEntity.noContent().build();
    }
}
