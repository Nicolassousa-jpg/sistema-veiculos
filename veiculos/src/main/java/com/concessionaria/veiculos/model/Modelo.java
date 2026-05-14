package com.concessionaria.veiculos.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "modelo")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Modelo extends EntidadeBase {

    @Column(nullable = false, length = 100)
    private String nome;

    // RELACIONAMENTO: vários modelos pertencem a UMA marca
    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "marca_id", nullable = false)
    // "marca_id" é o nome da coluna que vai guardar o ID da marca
    private Marca marca;
}