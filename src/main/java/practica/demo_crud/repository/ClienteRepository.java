package practica.demo_crud.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import practica.demo_crud.entity.Cliente;

public interface ClienteRepository extends JpaRepository<Cliente, Long> {

    boolean existsByRut(String rut);
    boolean existsByEmailIgnoreCase(String email);
    boolean existsByRutAndIdNot(String rut, Long id);
    boolean existsByEmailIgnoreCaseAndIdNot( String email, Long id);

}
