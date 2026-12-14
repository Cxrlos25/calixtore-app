package pe.com.calixtore.repository;

import java.util.List;

import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;

import pe.com.calixtore.entity.MovimientoInventarioEntity;

public interface MovimientoInventarioRepository
    extends JpaRepository<MovimientoInventarioEntity, Integer> {

    List<MovimientoInventarioEntity>
        findByFiguraIdFiguraOrderByFechaDesc(Integer idFigura);

    @EntityGraph(attributePaths = {"figura", "usuario"})
    List<MovimientoInventarioEntity> findTop5ByOrderByFechaDesc();
}
