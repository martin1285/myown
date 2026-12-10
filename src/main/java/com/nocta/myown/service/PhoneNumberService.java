package com.nocta.myown.service;

import java.util.Objects;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import com.google.i18n.phonenumbers.NumberParseException;
import com.google.i18n.phonenumbers.PhoneNumberUtil;
import com.google.i18n.phonenumbers.Phonenumber.PhoneNumber;

@Service
public class PhoneNumberService {

    private final PhoneNumberUtil phoneUtil =
            PhoneNumberUtil.getInstance();

    public String normalizarTelefono(String telefono) {

        if (telefono == null || telefono.isBlank()) {

            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "El teléfono es obligatorio"
            );
        }

        String numero = telefono.trim();

        if (!numero.startsWith("+")) {

            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "El teléfono debe incluir el código internacional"
            );
        }

        if (!numero.matches("^\\+?[0-9\\s().-]+$")) {

            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "El teléfono contiene caracteres inválidos"
            );
        }

        try {

            PhoneNumber phoneNumber =
                    phoneUtil.parse(numero, "ZZ");

            if (!phoneUtil.isValidNumber(phoneNumber)) {

                throw new ResponseStatusException(
                        HttpStatus.BAD_REQUEST,
                        "El número de teléfono no es válido"
                );
            }

            return phoneUtil.format(
                    phoneNumber,
                    PhoneNumberUtil.PhoneNumberFormat.E164
            );

        } catch (NumberParseException e) {

            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "El número de teléfono no es válido"
            );
        }
    }

    public String normalizarTelefonoActualizado(
            String telefonoNuevo,
            String telefonoActual
    ) {

        // Conservamos los teléfonos existentes cuando
        // el usuario no modifica su valor.

        if (
                telefonoNuevo != null &&
                !telefonoNuevo.isBlank() &&
                Objects.equals(
                        telefonoNuevo.trim(),
                        telefonoActual
                )
        ) {

            return telefonoActual;
        }

        return normalizarTelefono(telefonoNuevo);
    }
}