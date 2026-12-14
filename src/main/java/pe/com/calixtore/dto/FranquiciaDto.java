package pe.com.calixtore.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public final class FranquiciaDto {

    private FranquiciaDto() {
    }

    public record Request(
        @NotNull Integer idFormato,
        @NotBlank @Size(max = 100) String nombre,
        @Size(max = 255) String descripcion,
        @NotNull Boolean estado
    ) {
    }

    public record Response(
        Integer id,
        Integer idFormato,
        String formato,
        String nombre,
        String descripcion,
        Boolean estado
    ) {
    }
}
