package pe.com.calixtore.mapper;

import java.util.List;

import pe.com.calixtore.dto.VentaDto;
import pe.com.calixtore.entity.DetalleVentaEntity;
import pe.com.calixtore.entity.VentaEntity;

public final class VentaMapper {

    private VentaMapper() {
    }

    public static VentaDto.Response toResponse(
        VentaEntity entity,
        List<DetalleVentaEntity> detalles) {
        return new VentaDto.Response(
            entity.getIdVenta(),
            entity.getCliente().getIdCliente(),
            entity.getCliente().getNombres() + " "
                + entity.getCliente().getApellidos(),
            entity.getUsuario().getIdUsuario(),
            entity.getUsuario().getNombreUsuario(),
            entity.getMetodoPago().getIdMetodoPago(),
            entity.getMetodoPago().getNombre(),
            entity.getFecha(),
            entity.getSubtotal(),
            entity.getDescuento(),
            entity.getTotal(),
            entity.getEstado(),
            detalles.stream()
                .map(VentaMapper::toDetailResponse)
                .toList());
    }

    private static VentaDto.DetailResponse toDetailResponse(
        DetalleVentaEntity entity) {
        return new VentaDto.DetailResponse(
            entity.getIdDetalleVenta(),
            entity.getFigura().getIdFigura(),
            entity.getFigura().getNombre(),
            entity.getCantidad(),
            entity.getPrecioUnitario(),
            entity.getDescuento(),
            entity.getSubtotal());
    }
}
