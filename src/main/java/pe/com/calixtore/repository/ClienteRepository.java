package pe.com.calixtore.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import pe.com.calixtore.entity.ClienteEntity;

public interface ClienteRepository extends JpaRepository<ClienteEntity, Integer> {

    List<ClienteEntity> findByEstadoTrue();

    boolean existsByDocumentoIdentidad(String documentoIdentidad);

    boolean existsByCorreoIgnoreCase(String correo);

    long countByEstadoTrue();
}
