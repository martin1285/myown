package com.nocta.myown.request;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class ActualizarClienteRequest {

    @NotBlank
    private String nombre;

    private String apellido;

    @NotBlank
    private String telefono;

    @Email
    private String email;

    private String direccion;
    private String localidad;

    private String razonSocial;
    private String cuilCuit;

    private String notas;
}