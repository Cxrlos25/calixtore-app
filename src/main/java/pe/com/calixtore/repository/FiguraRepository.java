package pe.com.calixtore.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Lock;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import jakarta.persistence.LockModeType;
import pe.com.calixtore.entity.FiguraEntity;

public interface FiguraRepository extends JpaRepository<FiguraEntity, Integer> {

    @EntityGraph(attributePaths = {"franquicia.formato", "linea.marca"})
    List<FiguraEntity> findByEstadoTrue();

    @EntityGraph(attributePaths = {"franquicia.formato", "linea.marca"})
    Optional<FiguraEntity> findByIdFigura(Integer idFigura);

    @Lock(LockModeType.PESSIMISTIC_WRITE)
    @Query("select f from FiguraEntity f where f.idFigura = :id")
    Optional<FiguraEntity> findByIdForUpdate(@Param("id") Integer id);

    boolean existsByFranquiciaIdFranquiciaAndLineaIdLineaAndNombreIgnoreCase(
        Integer idFranquicia, Integer idLinea, String nombre);

    boolean existsByFranquiciaIdFranquiciaAndEstadoTrue(
        Integer idFranquicia);

    boolean existsByLineaIdLineaAndEstadoTrue(Integer idLinea);

    long countByEstadoTrue();

    @Query("select coalesce(sum(f.stockActual), 0) from FiguraEntity f "
        + "where f.estado = true")
    long sumStockActualByEstadoTrue();

    long countByEstadoTrueAndStockActualLessThanEqual(Integer stockActual);

    @EntityGraph(attributePaths = {"franquicia.formato", "linea.marca"})
    List<FiguraEntity>
        findByEstadoTrueAndStockActualLessThanEqualOrderByStockActualAscIdFiguraAsc(
            Integer stockActual);
}
