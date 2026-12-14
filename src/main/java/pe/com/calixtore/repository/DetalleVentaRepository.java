package pe.com.calixtore.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import pe.com.calixtore.entity.DetalleVentaEntity;

public interface DetalleVentaRepository
    extends JpaRepository<DetalleVentaEntity, Integer> {

    List<DetalleVentaEntity>
        findByVentaIdVentaOrderByIdDetalleVenta(Integer idVenta);
}
