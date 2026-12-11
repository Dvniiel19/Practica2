package practica.demo_crud.entity.redis;


import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.springframework.data.annotation.Id;
import org.springframework.data.redis.core.RedisHash;
import practica.demo_crud.dto.ClienteResponse;
import practica.demo_crud.entity.Cliente;

import java.time.LocalDate;

@RedisHash(value = "Cliente", timeToLive = 600)
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor

public class ClienteRedis {

    @Id
    private Long id;
    private String rut;
    private String nombre;
    private String email;
    private LocalDate fechaNacimiento;

    public static ClienteRedis from(Cliente c) {
        return new ClienteRedis(c.getId(), c.getRut(), c.getNombre(), c.getEmail(), c.getFechaNacimiento());
    }

    public ClienteResponse toResponse(){
        return new ClienteResponse(id, rut, nombre, email, fechaNacimiento);
    }

}
