package pe.com.calixtore.mapper;

import pe.com.calixtore.dto.RolDto;
import pe.com.calixtore.dto.UsuarioDto;
import pe.com.calixtore.entity.RolEntity;
import pe.com.calixtore.entity.UsuarioEntity;

public final class UsuarioMapper {

    private UsuarioMapper() {
    }

    public static RolEntity toEntity(RolDto.Request request) {
        return RolEntity.builder()
            .nombre(request.nombre())
            .descripcion(request.descripcion())
            .estado(request.estado())
            .build();
    }

    public static void update(RolEntity entity, RolDto.Request request) {
        entity.setNombre(request.nombre());
        entity.setDescripcion(request.descripcion());
        entity.setEstado(request.estado());
    }

    public static RolDto.Response toResponse(RolEntity entity) {
        return new RolDto.Response(
            entity.getIdRol(),
            entity.getNombre(),
            entity.getDescripcion(),
            entity.getEstado());
    }

    public static UsuarioEntity toEntity(
        UsuarioDto.Request request,
        RolEntity rol,
        String encodedPassword) {
        return UsuarioEntity.builder()
            .rol(rol)
            .nombreUsuario(request.nombreUsuario())
            .clave(encodedPassword)
            .nombreCompleto(request.nombreCompleto())
            .correo(request.correo())
            .estado(request.estado())
            .build();
    }

    public static void update(
        UsuarioEntity entity,
        UsuarioDto.Request request,
        RolEntity rol,
        String encodedPassword) {
        entity.setRol(rol);
        entity.setNombreUsuario(request.nombreUsuario());
        entity.setClave(encodedPassword);
        entity.setNombreCompleto(request.nombreCompleto());
        entity.setCorreo(request.correo());
        entity.setEstado(request.estado());
    }

    public static UsuarioDto.Response toResponse(UsuarioEntity entity) {
        return new UsuarioDto.Response(
            entity.getIdUsuario(),
            entity.getRol().getIdRol(),
            entity.getRol().getNombre(),
            entity.getNombreUsuario(),
            entity.getNombreCompleto(),
            entity.getCorreo(),
            entity.getEstado());
    }
}
