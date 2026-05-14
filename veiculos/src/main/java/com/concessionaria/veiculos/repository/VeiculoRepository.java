package com.concessionaria.veiculos.repository;

import com.concessionaria.veiculos.model.StatusVeiculo;
import com.concessionaria.veiculos.model.Veiculo;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.math.BigDecimal;
import java.util.List;

public interface VeiculoRepository extends JpaRepository<Veiculo, Long> {

    // Aqui escrevemos uma busca PERSONALIZADA com filtros opcionais.
    // Se o filtro for NULL, ele ignora aquele filtro.
    @Query("""
        SELECT v FROM Veiculo v
        WHERE (:marcaId IS NULL OR v.modelo.marca.id = :marcaId)
          AND (:modeloId IS NULL OR v.modelo.id = :modeloId)
          AND (:ano IS NULL OR v.ano = :ano)
          AND (:precoMin IS NULL OR v.preco >= :precoMin)
          AND (:precoMax IS NULL OR v.preco <= :precoMax)
          AND (:status IS NULL OR v.status = :status)
    """)
    List<Veiculo> filtrar(
        @Param("marcaId") Long marcaId,
        @Param("modeloId") Long modeloId,
        @Param("ano") Integer ano,
        @Param("precoMin") BigDecimal precoMin,
        @Param("precoMax") BigDecimal precoMax,
        @Param("status") StatusVeiculo status
    );
}