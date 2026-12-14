package pe.com.calixtore.mapper;

import pe.com.calixtore.dto.MovimientoInventarioDto;
import pe.com.calixtore.entity.MovimientoInventarioEntity;

public final class MovimientoInventarioMapper {

    private MovimientoInventarioMapper() {
    }

    public static MovimientoInventarioDto.Response toResponse(
        MovimientoInventarioEntity entity) {
        return new MovimientoInventarioDto.Response(
            entity.getIdMovimiento(),
            entity.getFigura().getIdFigura(),
            entity.getFigura().getNombre(),
            entity.getUsuario().getIdUsuario(),
            entity.getUsuario().getNombreUsuario(),
            entity.getTipoMovimiento(),
            entity.getCantidad(),
            entity.getObservacion(),
            entity.getFecha());
    }
}
