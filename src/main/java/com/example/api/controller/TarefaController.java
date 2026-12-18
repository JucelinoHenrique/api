package com.example.api.controller;

import com.example.api.dto.TarefaRequest;
import com.example.api.dto.TarefaResponse;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.net.URI;
import java.util.*;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;

@RestController
@RequestMapping("/api/v1/tarefas")
public class TarefaController {

    private final Map<Long, TarefaResponse> banco = new ConcurrentHashMap<>();
    private final AtomicLong seq = new AtomicLong(1);

    @GetMapping
    public ResponseEntity<List<TarefaResponse>> listar() {
        return ResponseEntity.ok(new ArrayList<>(banco.values()));
    }

    @GetMapping("/{id}")
    public ResponseEntity<TarefaResponse> buscarPorId(@PathVariable Long id) {
        TarefaResponse tarefa = banco.get(id);
        return (tarefa != null)
            ? ResponseEntity.ok(tarefa)
            : ResponseEntity.notFound().build();
    }

    @PostMapping
    public ResponseEntity<TarefaResponse> criar(@Valid @RequestBody TarefaRequest req) {
        Long id = seq.getAndIncrement();
        TarefaResponse nova = new TarefaResponse(id, req.titulo(), req.concluida());
        banco.put(id, nova);

        URI location = ServletUriComponentsBuilder.fromCurrentRequest()
            .path("/{id}")
            .buildAndExpand(id)
            .toUri();

        return ResponseEntity.created(location).body(nova); // 201 Created
    }

    @PutMapping("/{id}")
    public ResponseEntity<TarefaResponse> atualizar(@PathVariable Long id,
                                                    @Valid @RequestBody TarefaRequest req) {
        if (!banco.containsKey(id)) return ResponseEntity.notFound().build();
        TarefaResponse atualizada = new TarefaResponse(id, req.titulo(), req.concluida());
        banco.put(id, atualizada);
        return ResponseEntity.ok(atualizada); // 200 OK
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> remover(@PathVariable Long id) {
        if (banco.remove(id) == null) return ResponseEntity.notFound().build();
        return ResponseEntity.noContent().build(); // 204 No Content
    }
}