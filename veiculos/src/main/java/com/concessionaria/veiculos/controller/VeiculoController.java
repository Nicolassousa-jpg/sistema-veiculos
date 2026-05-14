package com.concessionaria.veiculos.controller;

import com.concessionaria.veiculos.model.StatusVeiculo;
import com.concessionaria.veiculos.model.Veiculo;
import com.concessionaria.veiculos.service.VeiculoService;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.util.List;

@RestController
@RequestMapping("/api/veiculos")
@CrossOrigin(origins = "*")
public class VeiculoController {

    private final VeiculoService service;

    public VeiculoController(VeiculoService service) {
        this.service = service;
    }

    // GET /api/veiculos → lista todos
    @GetMapping
    public List<Veiculo> listar() {
        return service.listar();
    }

    // GET /api/veiculos/1 → busca por ID
    @GetMapping("/{id}")
    public Veiculo buscar(@PathVariable Long id) {
        return service.buscar(id);
    }

    // POST /api/veiculos → cadastra (recebe JSON no body)
    @PostMapping
    public Veiculo criar(@RequestBody Veiculo v) {
        return service.salvar(v);
    }

    // PUT /api/veiculos/1 → atualiza
    @PutMapping("/{id}")
    public Veiculo atualizar(@PathVariable Long id, @RequestBody Veiculo v) {
        return service.atualizar(id, v);
    }

    // DELETE /api/veiculos/1 → remove
    @DeleteMapping("/{id}")
    public void remover(@PathVariable Long id) {
        service.remover(id);
    }

    // GET /api/veiculos/filtrar?marcaId=1&precoMin=50000&status=DISPONIVEL
    @GetMapping("/filtrar")
    public List<Veiculo> filtrar(
            @RequestParam(required = false) Long marcaId,
            @RequestParam(required = false) Long modeloId,
            @RequestParam(required = false) Integer ano,
            @RequestParam(required = false) BigDecimal precoMin,
            @RequestParam(required = false) BigDecimal precoMax,
            @RequestParam(required = false) StatusVeiculo status) {
        return service.filtrar(marcaId, modeloId, ano, precoMin, precoMax, status);
    }
}