package com.concessionaria.veiculos.repository;

import com.concessionaria.veiculos.model.Modelo;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ModeloRepository extends JpaRepository<Modelo, Long> {

    // Magia: só pelo NOME do método, o Spring cria a busca SQL automaticamente
    // "findByMarcaId" = busque modelos onde marca.id = X
    List<Modelo> findByMarcaId(Long marcaId);
}