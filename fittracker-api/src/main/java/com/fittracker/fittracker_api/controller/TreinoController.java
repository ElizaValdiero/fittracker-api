package com.fittracker.fittracker_api.controller;

import com.fittracker.fittracker_api.entity.Treino;
import com.fittracker.fittracker_api.entity.StatusTreino;
import com.fittracker.fittracker_api.service.TreinoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/treinos")
@CrossOrigin(origins = "*")
public class TreinoController {

    @Autowired
    private TreinoService treinoService;

    @PostMapping
    public ResponseEntity<Treino> criarTreino(@RequestBody Treino treino) {
        Treino novoTreino = treinoService.criarTreino(treino);
        return ResponseEntity.status(HttpStatus.CREATED).body(novoTreino);
    }

    @GetMapping
    public ResponseEntity<List<Treino>> listarTodos() {
        List<Treino> treinos = treinoService.listarTodos();
        return ResponseEntity.ok(treinos);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Treino> obterPorId(@PathVariable Long id) {
        Optional<Treino> treino = treinoService.obterPorId(id);
        return treino.map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    @GetMapping("/status/{status}")
    public ResponseEntity<List<Treino>> obterPorStatus(@PathVariable StatusTreino status) {
        List<Treino> treinos = treinoService.obterPorStatus(status);
        return ResponseEntity.ok(treinos);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Treino> atualizarTreino(@PathVariable Long id, @RequestBody Treino treinoAtualizado) {
        Treino treino = treinoService.atualizarTreino(id, treinoAtualizado);
        if (treino != null) {
            return ResponseEntity.ok(treino);
        }
        return ResponseEntity.notFound().build();
    }

    @PatchMapping("/{id}/status")
    public ResponseEntity<Treino> atualizarStatus(@PathVariable Long id, @RequestParam StatusTreino status) {
        Treino treino = treinoService.atualizarStatus(id, status);
        if (treino != null) {
            return ResponseEntity.ok(treino);
        }
        return ResponseEntity.notFound().build();
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletarTreino(@PathVariable Long id) {
        treinoService.deletarTreino(id);
        return ResponseEntity.noContent().build();
    }
}