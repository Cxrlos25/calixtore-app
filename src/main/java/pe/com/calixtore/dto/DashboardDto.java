package pe.com.calixtore.dto;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

import pe.com.calixtore.entity.TipoMovimiento;

public final class DashboardDto {

    private DashboardDto() {
    }

    public record Kpis(
        long figurasActivas,
        long unidadesStock,
        long figurasStockBajo,
        long ventasDia,
        BigDecimal ingresosTotales,
        long clientesActivos
    ) {
    }

    public record FiguraCritica(
        Integer id,
        String nombre,
        String franquicia,
        String linea,
        Integer stockActual
    ) {
    }

    public record VentaResumen(
        Integer id,
        LocalDateTime fecha,
        String cliente,
        String metodoPago,
        BigDecimal total,
        String vendedor
    ) {
    }

    public record MovimientoResumen(
        Integer id,
        LocalDateTime fecha,
        String figura,
        TipoMovimiento tipoMovimiento,
        Integer cantidad,
        String usuario
    ) {
    }

    public record Response(
        Kpis kpis,
        List<FiguraCritica> figurasCriticas,
        List<VentaResumen> ultimasVentas,
        List<MovimientoResumen> ultimosMovimientos
    ) {
    }
}
