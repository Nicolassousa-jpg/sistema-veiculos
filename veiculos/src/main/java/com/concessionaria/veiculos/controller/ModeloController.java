package com.concessionaria.veiculos.controller;

import com.concessionaria.veiculos.model.Modelo;
import com.concessionaria.veiculos.service.ModeloService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/modelos")
@CrossOrigin(origins = "*")
public class ModeloController {

    private final ModeloService service;

    public ModeloController(ModeloService service) {
        this.service = service;
    }

    @GetMapping
    public List<Modelo> listar() {
        return service.listar();
    }

    @GetMapping("/marca/{marcaId}")
    public List<Modelo> porMarca(@PathVariable Long marcaId) {
        return service.porMarca(marcaId);
    }

    @GetMapping("/{id}")
    public Modelo buscar(@PathVariable Long id) {
        return service.buscar(id);
    }

    @PostMapping
    public Modelo criar(@RequestBody Modelo m) {
        return service.salvar(m);
    }

    @DeleteMapping("/{id}")
    public void remover(@PathVariable Long id) {
        service.remover(id);
    }
}