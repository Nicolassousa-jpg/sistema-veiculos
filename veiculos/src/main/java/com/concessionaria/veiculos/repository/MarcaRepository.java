package com.concessionaria.veiculos.repository;

import com.concessionaria.veiculos.model.Marca;
import org.springframework.data.jpa.repository.JpaRepository;

// JpaRepository<Marca, Long> = "essa interface mexe com Marca, cujo ID é Long"
// Ele já te dá: save(), findById(), findAll(), deleteById() etc. DE GRAÇA!
public interface MarcaRepository extends JpaRepository<Marca, Long> {
}