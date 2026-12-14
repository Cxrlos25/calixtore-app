package pe.com.calixtore.dto.form;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PositiveOrZero;
import jakarta.validation.constraints.Size;
import lombok.Data;
import pe.com.calixtore.entity.TipoMovimiento;

@Data
public class MovimientoInventarioForm {

    @NotNull
    private Integer idFigura;

    @NotNull
    private Integer idUsuario;

    @NotNull
    private TipoMovimiento tipoMovimiento;

    @NotNull
    @PositiveOrZero
    private Integer cantidad;

    @Size(max = 255)
    private String observacion;
}
