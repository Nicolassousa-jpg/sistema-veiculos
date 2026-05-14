package com.concessionaria.veiculos.service;

import com.concessionaria.veiculos.model.Modelo;
import com.concessionaria.veiculos.repository.ModeloRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ModeloService {

    private final ModeloRepository repo;

    public ModeloService(ModeloRepository repo) {
        this.repo = repo;
    }

    public List<Modelo> listar() {
        return repo.findAll();
    }

    public List<Modelo> porMarca(Long marcaId) {
        return repo.findByMarcaId(marcaId);
    }

    public Modelo buscar(Long id) {
        return repo.findById(id)
                   .orElseThrow(() -> new RuntimeException("Modelo não encontrado"));
    }

    public Modelo salvar(Modelo m) {
        return repo.save(m);
    }

    public void remover(Long id) {
        repo.deleteById(id);
    }
}