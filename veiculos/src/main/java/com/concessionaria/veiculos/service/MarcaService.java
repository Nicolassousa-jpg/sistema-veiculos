package com.concessionaria.veiculos.service;

import com.concessionaria.veiculos.model.Marca;
import com.concessionaria.veiculos.repository.MarcaRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service  // diz ao Spring: "essa classe é um SERVIÇO, gerencie ela pra mim"
public class MarcaService {

    private final MarcaRepository repo;

    // Construtor: o Spring INJETA o repositório automaticamente aqui
    public MarcaService(MarcaRepository repo) {
        this.repo = repo;
    }

    public List<Marca> listar() {
        return repo.findAll();  // busca todas as marcas
    }

    public Marca buscar(Long id) {
        return repo.findById(id)
                   .orElseThrow(() -> new RuntimeException("Marca não encontrada"));
    }

    public Marca salvar(Marca m) {
        return repo.save(m);  // salva (cadastra ou atualiza)
    }

    public void remover(Long id) {
        repo.deleteById(id);
    }
}