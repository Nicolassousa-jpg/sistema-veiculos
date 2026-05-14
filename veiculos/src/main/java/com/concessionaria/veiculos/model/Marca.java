package com.concessionaria.veiculos.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity                       // diz: "isso é uma TABELA do banco"
@Table(name = "marca")        // nome da tabela no MySQL
@Getter                       // Lombok cria os getNome(), getId() etc
@Setter                       // Lombok cria os setNome() etc
@NoArgsConstructor            // cria construtor vazio: new Marca()
@AllArgsConstructor           // cria construtor com todos os campos
public class Marca extends EntidadeBase {  // HERDA o "id" de EntidadeBase

    @Column(nullable = false, unique = true, length = 80)
    // nullable=false → não pode ficar vazio
    // unique=true    → não pode ter duas marcas com mesmo nome
    // length=80      → tamanho máximo
    private String nome;
}