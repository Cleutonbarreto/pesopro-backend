package com.pesopro.app.repositories;

import com.pesopro.app.entities.Pesagem;
import com.pesopro.app.enums.StatusPesagem;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface PesagemRepository extends JpaRepository<Pesagem, Long> {
    Optional<Pesagem> findFirstByStatus(StatusPesagem status);

    int countByProducaoId(Long producaoId);

    // Este também será útil para o próximo passo:
    List<Pesagem> findByProducaoId(Long producaoId);

    List<Pesagem> findByStatusNot(StatusPesagem status);
}
