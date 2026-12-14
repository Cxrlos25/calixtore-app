package pe.com.calixtore.dto.form;

import java.math.BigDecimal;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.Data;

@Data
public class VentaItemForm {

    @NotNull
    private Integer idFigura;

    @NotNull
    @Positive
    private Integer cantidad;

    @NotNull
    @DecimalMin("0.0")
    private BigDecimal descuento = BigDecimal.ZERO;
}
