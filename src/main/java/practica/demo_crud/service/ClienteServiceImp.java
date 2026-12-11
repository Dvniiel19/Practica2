package practica.demo_crud.service;



import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import practica.demo_crud.dto.ClienteRequest;
import practica.demo_crud.dto.ClienteResponse;
import practica.demo_crud.entity.Cliente;
import practica.demo_crud.entity.redis.ClienteRedis;
import practica.demo_crud.exception.ClienteNoEncontradoException;
import practica.demo_crud.exception.DatoDuplicadoException;
import practica.demo_crud.repository.ClienteRedisRepository;
import practica.demo_crud.repository.ClienteRepository;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
@Slf4j
public class ClienteServiceImp implements ClienteService {

    private final ClienteRepository repository;
    private final ClienteRedisRepository redisRepository;

    @Override
    @Transactional
    public ClienteResponse crear(ClienteRequest request) {
        if(repository.existsByRut(request.rut())) {
            throw new DatoDuplicadoException("Ya existe un cliente con el rut " + request.rut());
        }

        if(repository.existsByEmailIgnoreCase(request.email())) {
            throw new DatoDuplicadoException("Ya existe un cliente con el email " + request.email());
        }

        Cliente cliente = new Cliente();
        copiarDatos(request, cliente);
        return ClienteResponse.from(repository.save(cliente));
    }

    @Override
    @Transactional(readOnly = true)
    public List<ClienteResponse> listar() {
        return repository.findAll().stream()
                .map(ClienteResponse::from)
                .toList();
    }

    @Override
    @Transactional(readOnly = true)
    public ClienteResponse obtener(Long id) {
        Optional<ClienteRedis> enCache = redisRepository.findById(id);
        if(enCache.isPresent()){
            log.info("Cliente {} encontrado en cache", id);
            return enCache.get().toResponse();
        }
        log.info("Cliente {} no esta en cache, consultando con Postgres...", id);
        Cliente cliente = buscarPorId(id);
        redisRepository.save(ClienteRedis.from(cliente));
        return ClienteResponse.from(cliente);
    }

    @Override
    @Transactional
    public ClienteResponse actualizar(Long id, ClienteRequest request) {
        Cliente cliente = buscarPorId(id);
        if(repository.existsByRutAndIdNot(request.rut(),id)){
            throw new DatoDuplicadoException("Ya existe otro cliente con el rut " + request.rut());
        }

        if(repository.existsByEmailIgnoreCaseAndIdNot(request.email(), id)){
            throw new DatoDuplicadoException("Ya existe otro cliente con el email " +request.email());
        }
        redisRepository.deleteById(id);
        copiarDatos(request, cliente);
        return ClienteResponse.from(repository.save(cliente));

    }

    @Override
    @Transactional
    public ClienteResponse actualizarPatch(Long id, ClienteRequest request) {
        Cliente cliente = buscarPorId(id);

        if (request.rut() != null) {
            if (repository.existsByRutAndIdNot(request.rut(), id)) {
                throw new DatoDuplicadoException("Ya existe otro cliente con el rut " + request.rut());
            }
            cliente.setRut(request.rut());
        }
        if (request.nombre() != null) {
            cliente.setNombre(request.nombre());
        }
        if (request.email() != null) {
            if (repository.existsByEmailIgnoreCaseAndIdNot(request.email(), id)) {
                throw new DatoDuplicadoException("Ya existe otro cliente con el email " + request.email());
            }
            cliente.setEmail(request.email());
        }
        if (request.fechaNacimiento() != null) {
            cliente.setFechaNacimiento(request.fechaNacimiento());
        }
        redisRepository.deleteById(id);
        return ClienteResponse.from(repository.save(cliente));
    }

    @Override
    @Transactional
    public void eliminar(Long id) {
        Cliente cliente = buscarPorId(id);
        redisRepository.deleteById(id);
        repository.delete(cliente);
    }

    private Cliente buscarPorId(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new ClienteNoEncontradoException(id));
    }
    private void copiarDatos(ClienteRequest request, Cliente cliente) {
        cliente.setRut(request.rut());
        cliente.setNombre(request.nombre());
        cliente.setEmail(request.email());
        cliente.setFechaNacimiento(request.fechaNacimiento());
    }

}
