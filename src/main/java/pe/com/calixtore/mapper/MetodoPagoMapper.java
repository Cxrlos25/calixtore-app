package pe.com.calixtore.mapper;

import pe.com.calixtore.dto.MetodoPagoDto;
import pe.com.calixtore.entity.MetodoPagoEntity;

public final class MetodoPagoMapper {

    private MetodoPagoMapper() {
    }

    public static MetodoPagoEntity toEntity(MetodoPagoDto.Request request) {
        return MetodoPagoEntity.builder()
            .nombre(request.nombre())
            .descripcion(request.descripcion())
            .estado(request.estado())
            .build();
    }

    public static void update(
        MetodoPagoEntity entity, MetodoPagoDto.Request request) {
        entity.setNombre(request.nombre());
        entity.setDescripcion(request.descripcion());
        entity.setEstado(request.estado());
    }

    public static MetodoPagoDto.Response toResponse(MetodoPagoEntity entity) {
        return new MetodoPagoDto.Response(
            entity.getIdMetodoPago(),
            entity.getNombre(),
            entity.getDescripcion(),
            entity.getEstado());
    }
}
