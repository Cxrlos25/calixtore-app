package pe.com.calixtore.dto;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

import jakarta.validation.Valid;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

public final class VentaDto {

    private VentaDto() {
    }

    public record ItemRequest(
        @NotNull Integer idFigura,
        @NotNull @Positive Integer cantidad,
        @NotNull @DecimalMin("0.0") BigDecimal descuento
    ) {
    }

    public record Request(
        @NotNull Integer idCliente,
        @NotNull Integer idUsuario,
        @NotNull Integer idMetodoPago,
        @NotNull @DecimalMin("0.0") BigDecimal descuento,
        @NotEmpty List<@Valid ItemRequest> items
    ) {
    }

    public record DetailResponse(
        Integer id,
        Integer idFigura,
        String figura,
        Integer cantidad,
        BigDecimal precioUnitario,
        BigDecimal descuento,
        BigDecimal subtotal
    ) {
    }

    public record Response(
        Integer id,
        Integer idCliente,
        String cliente,
        Integer idUsuario,
        String usuario,
        Integer idMetodoPago,
        String metodoPago,
        LocalDateTime fecha,
        BigDecimal subtotal,
        BigDecimal descuento,
        BigDecimal total,
        Boolean estado,
        List<DetailResponse> detalles
    ) {
    }
}
