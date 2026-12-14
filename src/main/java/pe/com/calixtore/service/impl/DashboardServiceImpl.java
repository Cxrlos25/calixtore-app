package pe.com.calixtore.service.impl;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import pe.com.calixtore.dto.DashboardDto;
import pe.com.calixtore.repository.ClienteRepository;
import pe.com.calixtore.repository.FiguraRepository;
import pe.com.calixtore.repository.MovimientoInventarioRepository;
import pe.com.calixtore.repository.VentaRepository;
import pe.com.calixtore.service.DashboardService;

@Service
public class DashboardServiceImpl implements DashboardService {

    private static final int STOCK_BAJO = 3;

    private final FiguraRepository figuraRepository;
    private final VentaRepository ventaRepository;
    private final ClienteRepository clienteRepository;
    private final MovimientoInventarioRepository movimientoRepository;

    public DashboardServiceImpl(
        FiguraRepository figuraRepository,
        VentaRepository ventaRepository,
        ClienteRepository clienteRepository,
        MovimientoInventarioRepository movimientoRepository) {
        this.figuraRepository = figuraRepository;
        this.ventaRepository = ventaRepository;
        this.clienteRepository = clienteRepository;
        this.movimientoRepository = movimientoRepository;
    }

    @Override
    @Transactional(readOnly = true)
    public DashboardDto.Response getDashboard() {
        var hoy = LocalDate.now();
        var inicio = LocalDateTime.of(hoy, LocalTime.MIN);
        var fin = inicio.plusDays(1);

        var kpis = new DashboardDto.Kpis(
            figuraRepository.countByEstadoTrue(),
            figuraRepository.sumStockActualByEstadoTrue(),
            figuraRepository.countByEstadoTrueAndStockActualLessThanEqual(
                STOCK_BAJO),
            ventaRepository.countByEstadoTrueAndFechaGreaterThanEqualAndFechaLessThan(
                inicio, fin),
            ventaRepository.sumTotalByEstadoTrue(),
            clienteRepository.countByEstadoTrue());

        List<DashboardDto.FiguraCritica> figurasCriticas =
            figuraRepository
                .findByEstadoTrueAndStockActualLessThanEqualOrderByStockActualAscIdFiguraAsc(
                    STOCK_BAJO)
                .stream()
                .map(figura -> new DashboardDto.FiguraCritica(
                    figura.getIdFigura(),
                    figura.getNombre(),
                    figura.getFranquicia().getNombre(),
                    figura.getLinea().getNombre(),
                    figura.getStockActual()))
                .toList();

        List<DashboardDto.VentaResumen> ultimasVentas =
            ventaRepository.findTop5ByEstadoTrueOrderByFechaDesc()
                .stream()
                .map(venta -> new DashboardDto.VentaResumen(
                    venta.getIdVenta(),
                    venta.getFecha(),
                    venta.getCliente().getNombres() + " "
                        + venta.getCliente().getApellidos(),
                    venta.getMetodoPago().getNombre(),
                    venta.getTotal(),
                    venta.getUsuario().getNombreUsuario()))
                .toList();

        List<DashboardDto.MovimientoResumen> ultimosMovimientos =
            movimientoRepository.findTop5ByOrderByFechaDesc()
                .stream()
                .map(movimiento -> new DashboardDto.MovimientoResumen(
                    movimiento.getIdMovimiento(),
                    movimiento.getFecha(),
                    movimiento.getFigura().getNombre(),
                    movimiento.getTipoMovimiento(),
                    movimiento.getCantidad(),
                    movimiento.getUsuario().getNombreUsuario()))
                .toList();

        return new DashboardDto.Response(
            kpis,
            figurasCriticas,
            ultimasVentas,
            ultimosMovimientos);
    }
}
