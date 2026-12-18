package com.example.api.dto;

import jakarta.validation.constraints.NotBlank;

public record TarefaRequest(
    @NotBlank(message = "O título é obrigatório") String titulo,
    boolean concluida
) {}