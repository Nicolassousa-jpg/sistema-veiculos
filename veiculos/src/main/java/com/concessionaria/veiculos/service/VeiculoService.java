package com.concessionaria.veiculos.service;

import com.concessionaria.veiculos.model.StatusVeiculo;
import com.concessionaria.veiculos.model.Veiculo;
import com.concessionaria.veiculos.repository.VeiculoRepository;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.List;

@Service
public class VeiculoService {

    private final VeiculoRepository repo;

    public VeiculoService(VeiculoRepository repo) {
        this.repo = repo;
    }

    public List<Veiculo> listar() {
        return repo.findAll();
    }

    public Veiculo buscar(Long id) {
        return repo.findById(id)
                   .orElseThrow(() -> new RuntimeException("Veículo não encontrado"));
    }

    public Veiculo salvar(Veiculo v) {
        return repo.save(v);
    }

    // Atualiza só os campos que normalmente mudam
    public Veiculo atualizar(Long id, Veiculo dados) {
        Veiculo v = buscar(id);
        v.setPreco(dados.getPreco());
        v.setQuilometragem(dados.getQuilometragem());
        v.setStatus(dados.getStatus());
        v.setCor(dados.getCor());
        return repo.save(v);
    }

    public void remover(Long id) {
        repo.deleteById(id);
    }

    public List<Veiculo> filtrar(Long marcaId, Long modeloId, Integer ano,
                                 BigDecimal precoMin, BigDecimal precoMax,
                                 StatusVeiculo status) {
        return repo.filtrar(marcaId, modeloId, ano, precoMin, precoMax, status);
    }
}