package practica.demo_crud.repository;

import org.springframework.data.repository.CrudRepository;
import practica.demo_crud.entity.redis.ClienteRedis;

public interface ClienteRedisRepository extends CrudRepository<ClienteRedis, Long> {
}
