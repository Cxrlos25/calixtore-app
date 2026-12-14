package pe.com.calixtore.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import pe.com.calixtore.entity.FormatoEntity;

public interface FormatoRepository extends JpaRepository<FormatoEntity, Integer> {

    List<FormatoEntity> findByEstadoTrue();

    boolean existsByNombreIgnoreCase(String nombre);

    boolean existsByNombreIgnoreCaseAndIdFormatoNot(
        String nombre, Integer idFormato);
}
