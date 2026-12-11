package practica.demo_crud.dto;

import practica.demo_crud.entity.Cliente;

import java.time.LocalDate;

public record ClienteResponse(
        Long id,
        String rut,
        String nombre,
        String email,
        LocalDate fechaNacimiento
) {
    public static ClienteResponse from(Cliente cliente){
        return new ClienteResponse(
                cliente.getId(),
                cliente.getRut(),
                cliente.getNombre(),
                cliente.getEmail(),
                cliente.getFechaNacimiento()
        );
    }
}
