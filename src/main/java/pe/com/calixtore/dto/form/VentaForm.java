package pe.com.calixtore.dto.form;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

import jakarta.validation.Valid;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class VentaForm {

    @NotNull
    private Integer idCliente;

    @NotNull
    private Integer idUsuario;

    @NotNull
    private Integer idMetodoPago;

    @NotNull
    @DecimalMin("0.0")
    private BigDecimal descuento = BigDecimal.ZERO;

    @NotEmpty
    @Valid
    private List<VentaItemForm> items = new ArrayList<>();
}
