package com.nocta.myown.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.nocta.myown.entity.Cliente;
import com.nocta.myown.entity.Usuario;

public interface ClienteRepository extends JpaRepository<Cliente, Long> {

    List<Cliente> findByUsuarioAndActivoTrueOrderByNombreAsc(
            Usuario usuario
    );

    List<Cliente> findByUsuarioOrderByNombreAsc(
            Usuario usuario
    );

    Optional<Cliente> findByIdAndUsuario(
            Long id,
            Usuario usuario
    );
}