package practica.demo_crud.service;

import practica.demo_crud.dto.ClienteRequest;
import practica.demo_crud.dto.ClienteResponse;

import java.util.List;

public interface ClienteService {
    ClienteResponse crear(ClienteRequest request);

    List<ClienteResponse> listar();

    ClienteResponse obtener( Long id);

    ClienteResponse actualizar(Long id, ClienteRequest request);

    ClienteResponse actualizarPatch(Long id, ClienteRequest request);
    void eliminar (Long id);
}
