package pe.com.calixtore.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public final class UsuarioDto {

    private UsuarioDto() {
    }

    public record Request(
        @NotNull Integer idRol,
        @NotBlank @Size(max = 50) String nombreUsuario,
        @NotBlank @Size(max = 255) String clave,
        @NotBlank @Size(max = 150) String nombreCompleto,
        @NotBlank @Email @Size(max = 150) String correo,
        @NotNull Boolean estado
    ) {
    }

    public record Response(
        Integer id,
        Integer idRol,
        String rol,
        String nombreUsuario,
        String nombreCompleto,
        String correo,
        Boolean estado
    ) {
    }
}
