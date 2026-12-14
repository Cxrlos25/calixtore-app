package pe.com.calixtore.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import pe.com.calixtore.entity.MetodoPagoEntity;

public interface MetodoPagoRepository
    extends JpaRepository<MetodoPagoEntity, Integer> {

    List<MetodoPagoEntity> findByEstadoTrue();

    boolean existsByNombreIgnoreCase(String nombre);
}
