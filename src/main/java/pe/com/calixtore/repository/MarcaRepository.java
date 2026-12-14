package pe.com.calixtore.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import pe.com.calixtore.entity.MarcaEntity;

public interface MarcaRepository extends JpaRepository<MarcaEntity, Integer> {

    List<MarcaEntity> findByEstadoTrue();

    boolean existsByNombreIgnoreCase(String nombre);

    boolean existsByNombreIgnoreCaseAndIdMarcaNot(
        String nombre, Integer idMarca);
}
