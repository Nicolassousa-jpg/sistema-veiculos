package com.concessionaria.veiculos.model;

import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.MappedSuperclass;
import lombok.Getter;
import lombok.Setter;

// @MappedSuperclass diz: "essa classe vai ser herdada por outras entidades"
@MappedSuperclass
@Getter  // Lombok cria automaticamente os métodos getId()
@Setter  // Lombok cria automaticamente os métodos setId()
public abstract class EntidadeBase {

    @Id  // diz que este atributo é a CHAVE PRIMÁRIA da tabela
    @GeneratedValue(strategy = GenerationType.IDENTITY) // o banco gera o ID automático (1, 2, 3...)
    private Long id;
}