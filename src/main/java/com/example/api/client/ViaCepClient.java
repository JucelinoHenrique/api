package com.example.api.client;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.client.RestClient;

@RestController
@RequestMapping("/api/v1/enderecos")
public class ViaCepClient {

    private final RestClient restClient;

    public ViaCepClient() {
        this.restClient = RestClient.builder()
            .baseUrl("https://viacep.com.br/ws")
            .build();
    }

    @GetMapping("/{cep}")
    public ResponseEntity<String> consultarCep(@PathVariable String cep) {
        String resposta = restClient.get()
            .uri("/{cep}/json/", cep)
            .retrieve()
            .body(String.class);

        return ResponseEntity.ok(resposta);
    }
}