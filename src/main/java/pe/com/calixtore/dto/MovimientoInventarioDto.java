package pe.com.calixtore.dto;

import java.time.LocalDateTime;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PositiveOrZero;
import jakarta.validation.constraints.Size;
import pe.com.calixtore.entity.TipoMovimiento;

public final class MovimientoInventarioDto {

    private MovimientoInventarioDto() {
    }

    public record Request(
        @NotNull Integer idFigura,
        @NotNull Integer idUsuario,
        @NotNull TipoMovimiento tipoMovimiento,
        @NotNull @PositiveOrZero Integer cantidad,
        @Size(max = 255) String observacion
    ) {
    }

    public record Response(
        Integer id,
        Integer idFigura,
        String figura,
        Integer idUsuario,
        String usuario,
        TipoMovimiento tipoMovimiento,
        Integer cantidad,
        String observacion,
        LocalDateTime fecha
    ) {
    }
}
