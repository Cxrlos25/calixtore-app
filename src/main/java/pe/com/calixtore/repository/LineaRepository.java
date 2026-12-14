package pe.com.calixtore.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import pe.com.calixtore.entity.LineaEntity;

public interface LineaRepository extends JpaRepository<LineaEntity, Integer> {

    List<LineaEntity> findByEstadoTrue();

    List<LineaEntity> findByMarcaIdMarcaAndEstadoTrue(Integer idMarca);

    boolean existsByMarcaIdMarcaAndNombreIgnoreCase(
        Integer idMarca, String nombre);

    boolean existsByMarcaIdMarcaAndNombreIgnoreCaseAndIdLineaNot(
        Integer idMarca, String nombre, Integer idLinea);

    boolean existsByMarcaIdMarcaAndEstadoTrue(Integer idMarca);
}
