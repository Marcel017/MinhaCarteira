package com.minhacarteira.repositorio;

import com.minhacarteira.modelo.Investimento;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface InvestimentoRepositorio extends JpaRepository<Investimento, Long> {

    @Query("SELECT DISTINCT i.nomeDoAtivo FROM Investimento i ORDER BY i.nomeDoAtivo")
    List<String> buscarAtivosUnicos();
}
