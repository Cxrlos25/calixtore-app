package pe.com.calixtore.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public final class ClienteDto {

    private ClienteDto() {
    }

    public record Request(
        @NotBlank @Size(max = 100) String nombres,
        @NotBlank @Size(max = 100) String apellidos,
        @NotBlank @Size(max = 20) String documentoIdentidad,
        @NotBlank @Size(max = 255) String direccion,
        @NotBlank @Size(max = 20) String telefono,
        @NotBlank @Email @Size(max = 150) String correo,
        @NotNull Boolean estado
    ) {
    }

    public record Response(
        Integer id,
        String nombres,
        String apellidos,
        String documentoIdentidad,
        String direccion,
        String telefono,
        String correo,
        Boolean estado
    ) {
    }
}
