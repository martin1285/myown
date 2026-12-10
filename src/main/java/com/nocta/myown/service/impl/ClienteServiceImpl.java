package com.nocta.myown.service.impl;


import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import com.nocta.myown.entity.Cliente;
import com.nocta.myown.entity.Usuario;
import com.nocta.myown.mapper.ClienteMapper;
import com.nocta.myown.repository.ClienteRepository;
import com.nocta.myown.request.ActualizarClienteRequest;
import com.nocta.myown.request.CrearClienteRequest;
import com.nocta.myown.response.ClienteResponse;
import com.nocta.myown.service.ClienteService;
import com.nocta.myown.service.PhoneNumberService;

@Service
public class ClienteServiceImpl implements ClienteService {

    private final ClienteRepository clienteRepository;

    private final PhoneNumberService phoneNumberService;

    public ClienteServiceImpl(
            ClienteRepository clienteRepository,
            PhoneNumberService phoneNumberService
    ) {

        this.clienteRepository = clienteRepository;

        this.phoneNumberService = phoneNumberService;
    }

    @Override
    @Transactional(readOnly = true)
    public List<ClienteResponse> obtenerClientes(
            Usuario usuario,
            boolean incluirInactivos
    ) {

        List<Cliente> clientes;

        if (incluirInactivos) {

            clientes = clienteRepository
                    .findByUsuarioOrderByNombreAsc(usuario);

        } else {

            clientes = clienteRepository
                    .findByUsuarioAndActivoTrueOrderByNombreAsc(usuario);
        }

        return clientes
                .stream()
                .map(ClienteMapper::toResponse)
                .toList();
    }

    @Override
    @Transactional(readOnly = true)
    public ClienteResponse obtenerCliente(
            Usuario usuario,
            Long clienteId
    ) {

        Cliente cliente =
                buscarClienteDelUsuario(
                        clienteId,
                        usuario
                );

        return ClienteMapper.toResponse(cliente);
    }

    @Override
    @Transactional
    public ClienteResponse crearCliente(
            Usuario usuario,
            CrearClienteRequest request
    ) {

        String telefonoNormalizado =
                phoneNumberService.normalizarTelefono(
                        request.getTelefono()
                );

        Cliente cliente = new Cliente();

        cliente.setUsuario(usuario);

        cliente.setNombre(
                limpiar(request.getNombre())
        );

        cliente.setApellido(
                limpiarOpcional(request.getApellido())
        );

        cliente.setTelefono(
                telefonoNormalizado
        );

        cliente.setEmail(
                limpiarOpcional(request.getEmail())
        );

        cliente.setDireccion(
                limpiarOpcional(request.getDireccion())
        );

        cliente.setLocalidad(
                limpiarOpcional(request.getLocalidad())
        );

        cliente.setRazonSocial(
                limpiarOpcional(request.getRazonSocial())
        );

        cliente.setCuilCuit(
                limpiarOpcional(request.getCuilCuit())
        );

        cliente.setNotas(
                limpiarOpcional(request.getNotas())
        );

        Cliente guardado =
                clienteRepository.save(cliente);

        return ClienteMapper.toResponse(guardado);
    }

    @Override
    @Transactional
    public ClienteResponse actualizarCliente(
            Usuario usuario,
            Long clienteId,
            ActualizarClienteRequest request
    ) {

        Cliente cliente =
                buscarClienteDelUsuario(
                        clienteId,
                        usuario
                );

        String telefonoNormalizado =
                phoneNumberService.normalizarTelefonoActualizado(
                        request.getTelefono(),
                        cliente.getTelefono()
                );

        cliente.setNombre(
                limpiar(request.getNombre())
        );

        cliente.setApellido(
                limpiarOpcional(request.getApellido())
        );

        cliente.setTelefono(
                telefonoNormalizado
        );

        cliente.setEmail(
                limpiarOpcional(request.getEmail())
        );

        cliente.setDireccion(
                limpiarOpcional(request.getDireccion())
        );

        cliente.setLocalidad(
                limpiarOpcional(request.getLocalidad())
        );

        cliente.setRazonSocial(
                limpiarOpcional(request.getRazonSocial())
        );

        cliente.setCuilCuit(
                limpiarOpcional(request.getCuilCuit())
        );

        cliente.setNotas(
                limpiarOpcional(request.getNotas())
        );

        Cliente guardado =
                clienteRepository.saveAndFlush(cliente);

        return ClienteMapper.toResponse(guardado);
    }

    @Override
    @Transactional
    public void desactivarCliente(
            Usuario usuario,
            Long clienteId
    ) {

        Cliente cliente =
                buscarClienteDelUsuario(
                        clienteId,
                        usuario
                );

        cliente.setActivo(false);

        clienteRepository.save(cliente);
    }

    @Override
    @Transactional
    public ClienteResponse reactivarCliente(
            Usuario usuario,
            Long clienteId
    ) {

        Cliente cliente =
                buscarClienteDelUsuario(
                        clienteId,
                        usuario
                );

        if (cliente.isActivo()) {

            return ClienteMapper.toResponse(cliente);
        }

        cliente.setActivo(true);

        Cliente guardado =
                clienteRepository.saveAndFlush(cliente);

        return ClienteMapper.toResponse(guardado);
    }

    private Cliente buscarClienteDelUsuario(
            Long clienteId,
            Usuario usuario
    ) {

        return clienteRepository
                .findByIdAndUsuario(
                        clienteId,
                        usuario
                )
                .orElseThrow(
                        () -> new ResponseStatusException(
                                HttpStatus.NOT_FOUND,
                                "Cliente no encontrado"
                        )
                );
    }

    private String limpiar(String valor) {

        return valor.trim();
    }

    private String limpiarOpcional(String valor) {

        if (valor == null || valor.isBlank()) {

            return null;
        }

        return valor.trim();
    }
}