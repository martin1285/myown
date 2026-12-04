package com.nocta.myown.controller;


import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.nocta.myown.entity.Usuario;
import com.nocta.myown.request.ActualizarClienteRequest;
import com.nocta.myown.request.CrearClienteRequest;
import com.nocta.myown.response.ClienteResponse;
import com.nocta.myown.service.ClienteService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/clientes")
public class ClienteController {

    private final ClienteService clienteService;

    public ClienteController(
            ClienteService clienteService
    ) {
        this.clienteService = clienteService;
    }

    @GetMapping
    public ResponseEntity<List<ClienteResponse>> obtenerClientes(
            Authentication authentication,
            @RequestParam(
                    name = "incluirInactivos",
                    defaultValue = "false"
            ) boolean incluirInactivos
    ) {

        Usuario usuario =
                (Usuario) authentication.getPrincipal();

        return ResponseEntity.ok(
                clienteService.obtenerClientes(
                        usuario,
                        incluirInactivos
                )
        );
    }

    @GetMapping("/{id}")
    public ResponseEntity<ClienteResponse> obtenerCliente(
            Authentication authentication,
            @PathVariable Long id
    ) {

        Usuario usuario =
                (Usuario) authentication.getPrincipal();

        return ResponseEntity.ok(
                clienteService.obtenerCliente(
                        usuario,
                        id
                )
        );
    }

    @PostMapping
    public ResponseEntity<ClienteResponse> crearCliente(
            Authentication authentication,
            @RequestBody @Valid CrearClienteRequest request
    ) {

        Usuario usuario =
                (Usuario) authentication.getPrincipal();

        ClienteResponse response =
                clienteService.crearCliente(
                        usuario,
                        request
                );

        return ResponseEntity.ok(response);
    }

    @PutMapping("/{id}")
    public ResponseEntity<ClienteResponse> actualizarCliente(
            Authentication authentication,
            @PathVariable Long id,
            @RequestBody @Valid ActualizarClienteRequest request
    ) {

        Usuario usuario =
                (Usuario) authentication.getPrincipal();

        ClienteResponse response =
                clienteService.actualizarCliente(
                        usuario,
                        id,
                        request
                );

        return ResponseEntity.ok(response);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> desactivarCliente(
            Authentication authentication,
            @PathVariable Long id
    ) {

        Usuario usuario =
                (Usuario) authentication.getPrincipal();

        clienteService.desactivarCliente(
                usuario,
                id
        );

        return ResponseEntity.noContent().build();
    }

    @PatchMapping("/{id}/reactivar")
    public ResponseEntity<ClienteResponse> reactivarCliente(
            Authentication authentication,
            @PathVariable Long id
    ) {

        Usuario usuario =
                (Usuario) authentication.getPrincipal();

        ClienteResponse response =
                clienteService.reactivarCliente(
                        usuario,
                        id
                );

        return ResponseEntity.ok(response);
    }
}