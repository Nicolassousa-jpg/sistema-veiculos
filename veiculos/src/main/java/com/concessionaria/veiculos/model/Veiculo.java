package com.concessionaria.veiculos.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;

@Entity
@Table(name = "veiculo")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Veiculo extends EntidadeBase {

    // Cada veículo pertence a um Modelo (que por sua vez pertence a uma Marca)
    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "modelo_id", nullable = false)
    private Modelo modelo;

    @Column(nullable = false)
    private Integer ano;

    @Column(nullable = false, length = 40)
    private String cor;

    // BigDecimal é usado para DINHEIRO (mais preciso que double)
    @Column(nullable = false, precision = 12, scale = 2)
    // 12 dígitos no total, 2 depois da vírgula (ex: 9999999999.99)
    private BigDecimal preco;

    @Column(nullable = false)
    private Integer quilometragem;

    // Guarda o status como TEXTO no banco (DISPONIVEL, VENDIDO...)
    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 20)
    private StatusVeiculo status;
}