package com.nocta.myown.service;

import java.util.List;

import com.nocta.myown.entity.Usuario;
import com.nocta.myown.request.ActualizarClienteRequest;
import com.nocta.myown.request.CrearClienteRequest;
import com.nocta.myown.response.ClienteResponse;

public interface ClienteService {

    List<ClienteResponse> obtenerClientes(
            Usuario usuario,
            boolean incluirInactivos
    );

    ClienteResponse obtenerCliente(
            Usuario usuario,
            Long clienteId
    );

    ClienteResponse crearCliente(
            Usuario usuario,
            CrearClienteRequest request
    );

    ClienteResponse actualizarCliente(
            Usuario usuario,
            Long clienteId,
            ActualizarClienteRequest request
    );

    void desactivarCliente(
            Usuario usuario,
            Long clienteId
    );

    ClienteResponse reactivarCliente(
            Usuario usuario,
            Long clienteId
    );
}