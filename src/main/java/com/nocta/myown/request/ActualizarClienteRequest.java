package com.nocta.myown.request;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class ActualizarClienteRequest {

    @NotBlank
    @Size(max = 150)
    private String nombre;

    @Size(max = 150)
    private String apellido;

    @NotBlank
    @Size(max = 30)
    private String telefono;

    @Email
    @Size(max = 150)
    private String email;

    @Size(max = 250)
    private String direccion;

    @Size(max = 150)
    private String localidad;

    @Size(max = 200)
    private String razonSocial;

    @Size(max = 20)
    private String cuilCuit;

    @Size(max = 1000)
    private String notas;
}