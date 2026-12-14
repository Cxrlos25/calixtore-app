package pe.com.calixtore.dto;

import java.math.BigDecimal;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PositiveOrZero;
import jakarta.validation.constraints.Size;

public final class FiguraDto {

    private FiguraDto() {
    }

    public record Request(
        @NotNull Integer idFranquicia,
        @NotNull Integer idLinea,
        @NotBlank @Size(max = 150) String nombre,
        @NotBlank @Size(max = 150) String personaje,
        @NotBlank @Size(max = 20) String escala,
        @NotNull @DecimalMin("0.0") BigDecimal precio,
        @NotNull @PositiveOrZero Integer stockActual,
        String imagenUrl,
        @NotNull Boolean estado
    ) {
    }

    public record Response(
        Integer id,
        Integer idFranquicia,
        String franquicia,
        Integer idFormato,
        String formato,
        Integer idLinea,
        String linea,
        Integer idMarca,
        String marca,
        String nombre,
        String personaje,
        String escala,
        BigDecimal precio,
        Integer stockActual,
        String imagenUrl,
        Boolean estado,
        Integer version
    ) {
    }
}
