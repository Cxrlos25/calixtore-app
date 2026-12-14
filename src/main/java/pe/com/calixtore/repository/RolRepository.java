package pe.com.calixtore.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import pe.com.calixtore.entity.RolEntity;

public interface RolRepository extends JpaRepository<RolEntity, Integer> {

    List<RolEntity> findByEstadoTrue();

    boolean existsByNombreIgnoreCase(String nombre);
}
