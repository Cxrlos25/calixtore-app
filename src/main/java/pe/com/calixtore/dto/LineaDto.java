package pe.com.calixtore.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public final class LineaDto {

    private LineaDto() {
    }

    public record Request(
        @NotNull Integer idMarca,
        @NotBlank @Size(max = 100) String nombre,
        @Size(max = 255) String descripcion,
        @NotNull Boolean estado
    ) {
    }

    public record Response(
        Integer id,
        Integer idMarca,
        String marca,
        String nombre,
        String descripcion,
        Boolean estado
    ) {
    }
}
