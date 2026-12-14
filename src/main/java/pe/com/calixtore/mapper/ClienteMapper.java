package pe.com.calixtore.mapper;

import pe.com.calixtore.dto.ClienteDto;
import pe.com.calixtore.entity.ClienteEntity;

public final class ClienteMapper {

    private ClienteMapper() {
    }

    public static ClienteEntity toEntity(ClienteDto.Request request) {
        return ClienteEntity.builder()
            .nombres(request.nombres())
            .apellidos(request.apellidos())
            .documentoIdentidad(request.documentoIdentidad())
            .direccion(request.direccion())
            .telefono(request.telefono())
            .correo(request.correo())
            .estado(request.estado())
            .build();
    }

    public static void update(
        ClienteEntity entity, ClienteDto.Request request) {
        entity.setNombres(request.nombres());
        entity.setApellidos(request.apellidos());
        entity.setDocumentoIdentidad(request.documentoIdentidad());
        entity.setDireccion(request.direccion());
        entity.setTelefono(request.telefono());
        entity.setCorreo(request.correo());
        entity.setEstado(request.estado());
    }

    public static ClienteDto.Response toResponse(ClienteEntity entity) {
        return new ClienteDto.Response(
            entity.getIdCliente(),
            entity.getNombres(),
            entity.getApellidos(),
            entity.getDocumentoIdentidad(),
            entity.getDireccion(),
            entity.getTelefono(),
            entity.getCorreo(),
            entity.getEstado());
    }
}
