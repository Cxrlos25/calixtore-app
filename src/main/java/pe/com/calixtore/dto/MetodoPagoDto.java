package pe.com.calixtore.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public final class MetodoPagoDto {

    private MetodoPagoDto() {
    }

    public record Request(
        @NotBlank @Size(max = 50) String nombre,
        @Size(max = 255) String descripcion,
        @NotNull Boolean estado
    ) {
    }

    public record Response(
        Integer id,
        String nombre,
        String descripcion,
        Boolean estado
    ) {
    }
}
