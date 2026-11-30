package com.nocta.myown.response;

import java.time.LocalDateTime;

import com.nocta.myown.entity.Usuario;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class ClienteResponse {
	
	private Long id;
	private String nombre;
	private String apellido;
	private String telefono;
	private String email;
	private String direccion;
	private String localidad;
	private String razonSocial;
	private String cuilCuit;
	private String notas;
	private boolean activo = true;
	private LocalDateTime fechaAlta;
	private LocalDateTime fechaModificacion;

}
