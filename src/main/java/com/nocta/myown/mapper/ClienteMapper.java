package com.nocta.myown.mapper;

import com.nocta.myown.entity.Cliente;
import com.nocta.myown.response.ClienteResponse;

public final class ClienteMapper {

    private ClienteMapper() {
    }

    public static ClienteResponse toResponse(Cliente cliente) {

        return new ClienteResponse(
                cliente.getId(),
                cliente.getNombre(),
                cliente.getApellido(),
                cliente.getTelefono(),
                cliente.getEmail(),
                cliente.getDireccion(),
                cliente.getLocalidad(),
                cliente.getRazonSocial(),
                cliente.getCuilCuit(),
                cliente.getNotas(),
                cliente.isActivo(),
                cliente.getFechaAlta(),
                cliente.getFechaModificacion()
        );
    }
}