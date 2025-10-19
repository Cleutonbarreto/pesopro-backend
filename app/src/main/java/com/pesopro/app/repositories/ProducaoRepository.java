package com.pesopro.app.repositories;

import com.pesopro.app.entities.Pesagem;
import com.pesopro.app.entities.Producao;
import com.pesopro.app.enums.StatusPesagem;
import com.pesopro.app.enums.StatusProducao;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

public interface ProducaoRepository extends JpaRepository<Producao, Long> {
    Optional<Producao> findFirstByStatus(StatusProducao status);
    Optional<Producao> findFirstByDataProducaoFinalizadaIsNull();
    Optional<Producao> findFirstByStatusOrderByDataProducaoDesc(StatusProducao status);
    List<Producao> findByDataProducaoBetween(LocalDateTime inicio, LocalDateTime fim);


}
