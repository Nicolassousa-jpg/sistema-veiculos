package com.concessionaria.veiculos.controller;

import com.concessionaria.veiculos.model.Marca;
import com.concessionaria.veiculos.service.MarcaService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController                         // diz: "essa classe responde requisições HTTP"
@RequestMapping("/api/marcas")          // todas as URLs aqui começam com /api/marcas
@CrossOrigin(origins = "*")             // permite acesso de qualquer lugar (front-end)
public class MarcaController {

    private final MarcaService service;

    public MarcaController(MarcaService service) {
        this.service = service;
    }

    // GET http://localhost:8080/api/marcas → lista todas
    @GetMapping
    public List<Marca> listar() {
        return service.listar();
    }

    // GET http://localhost:8080/api/marcas/1 → busca a marca de ID 1
    @GetMapping("/{id}")
    public Marca buscar(@PathVariable Long id) {
        return service.buscar(id);
    }

    // POST http://localhost:8080/api/marcas → cadastra (recebe JSON no body)
    @PostMapping
    public Marca criar(@RequestBody Marca m) {
        return service.salvar(m);
    }

    // DELETE http://localhost:8080/api/marcas/1 → remove a marca de ID 1
    @DeleteMapping("/{id}")
    public void remover(@PathVariable Long id) {
        service.remover(id);
    }
}