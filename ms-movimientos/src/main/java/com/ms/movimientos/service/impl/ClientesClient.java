package com.ms.movimientos.service.impl;

import com.ms.movimientos.exception.ResourceNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;

@Service
@RequiredArgsConstructor
public class ClientesClient {

    private final WebClient webClient;

    @Value("${clientes.service.url}")
    private String clientesUrl;


    public void validarClienteExiste(Long clienteId) {
        try {
            webClient.get()
                    .uri(clientesUrl + "/clientes/{id}", clienteId)
                    .retrieve()
                    .toBodilessEntity()
                    .block();
        } catch (Exception e) {
            throw new ResourceNotFoundException("Cliente no existe con id: " + clienteId);
        }
    }

}
