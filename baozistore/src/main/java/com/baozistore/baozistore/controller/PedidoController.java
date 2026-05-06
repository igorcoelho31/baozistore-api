package com.baozistore.baozistore.controller;

import com.baozistore.baozistore.model.Pedido;
import com.baozistore.baozistore.repository.PedidoRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/pedidos")
public class PedidoController {

    private final PedidoRepository repo;
    public PedidoController(PedidoRepository repo) { this.repo = repo; }

    @PostMapping
    public Pedido criar(@RequestBody Pedido p) { return repo.save(p); }

    @GetMapping
    public List<Pedido> listar() { return repo.findAll(); }

    @GetMapping("/{id}")
    public ResponseEntity<Pedido> buscar(@PathVariable Long id) {
        return repo.findById(id).map(ResponseEntity::ok).orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> apagar(@PathVariable Long id) {
        if (!repo.existsById(id)) return ResponseEntity.notFound().build();
        repo.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}
