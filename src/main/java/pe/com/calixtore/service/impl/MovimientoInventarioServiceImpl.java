package pe.com.calixtore.service.impl;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import pe.com.calixtore.dto.MovimientoInventarioDto;
import pe.com.calixtore.entity.TipoMovimiento;
import pe.com.calixtore.exception.BusinessRuleException;
import pe.com.calixtore.exception.ResourceNotFoundException;
import pe.com.calixtore.exception.StockInsufficientException;
import pe.com.calixtore.mapper.MovimientoInventarioMapper;
import pe.com.calixtore.repository.FiguraRepository;
import pe.com.calixtore.repository.MovimientoInventarioRepository;
import pe.com.calixtore.repository.UsuarioRepository;
import pe.com.calixtore.service.MovimientoInventarioService;

@Service
public class MovimientoInventarioServiceImpl
    implements MovimientoInventarioService {

    private final MovimientoInventarioRepository repository;
    private final FiguraRepository figuraRepository;
    private final UsuarioRepository usuarioRepository;

    public MovimientoInventarioServiceImpl(
        MovimientoInventarioRepository repository,
        FiguraRepository figuraRepository,
        UsuarioRepository usuarioRepository) {
        this.repository = repository;
        this.figuraRepository = figuraRepository;
        this.usuarioRepository = usuarioRepository;
    }

    @Override
    @Transactional(readOnly = true)
    public List<MovimientoInventarioDto.Response> findAll() {
        return repository.findAll().stream()
            .map(MovimientoInventarioMapper::toResponse)
            .toList();
    }

    @Override
    @Transactional(readOnly = true)
    public List<MovimientoInventarioDto.Response> findByFigura(
        Integer idFigura) {
        return repository.findByFiguraIdFiguraOrderByFechaDesc(idFigura)
            .stream()
            .map(MovimientoInventarioMapper::toResponse)
            .toList();
    }

    @Override
    @Transactional(readOnly = true)
    public MovimientoInventarioDto.Response findById(Integer id) {
        var movimiento = repository.findById(id)
            .orElseThrow(() -> new ResourceNotFoundException(
                "Movimiento no encontrado: " + id));
        return MovimientoInventarioMapper.toResponse(movimiento);
    }

    @Override
    @Transactional
    public MovimientoInventarioDto.Response registrar(
        MovimientoInventarioDto.Request request) {
        var figura = figuraRepository.findByIdForUpdate(request.idFigura())
            .orElseThrow(() -> new ResourceNotFoundException(
                "Figura no encontrada: " + request.idFigura()));
        if (!figura.getEstado()) {
            throw new BusinessRuleException("La figura está inactiva");
        }

        var usuario = usuarioRepository.findById(request.idUsuario())
            .orElseThrow(() -> new ResourceNotFoundException(
                "Usuario no encontrado: " + request.idUsuario()));
        if (!usuario.getEstado()) {
            throw new BusinessRuleException("El usuario está inactivo");
        }

        if (request.tipoMovimiento() == null) {
            throw new BusinessRuleException(
                "El tipo de movimiento es obligatorio");
        }

        int cantidadMovimiento;
        int stockActual = figura.getStockActual();
        if (request.tipoMovimiento() == TipoMovimiento.INGRESO) {
            requirePositive(request.cantidad());
            figura.setStockActual(stockActual + request.cantidad());
            cantidadMovimiento = request.cantidad();
        } else if (request.tipoMovimiento() == TipoMovimiento.SALIDA) {
            requirePositive(request.cantidad());
            if (stockActual < request.cantidad()) {
                throw new StockInsufficientException(
                    "Stock insuficiente para la figura " + figura.getNombre());
            }
            figura.setStockActual(stockActual - request.cantidad());
            cantidadMovimiento = request.cantidad();
        } else {
            if (request.cantidad() == null || request.cantidad() < 0) {
                throw new BusinessRuleException(
                    "AJUSTE requiere una cantidad objetivo mayor o igual a cero");
            }
            int stockObjetivo = request.cantidad();
            if (stockActual == stockObjetivo) {
                throw new BusinessRuleException(
                    "El ajuste debe cambiar el stock actual");
            }
            cantidadMovimiento = Math.abs(stockObjetivo - stockActual);
            figura.setStockActual(stockObjetivo);
        }

        figuraRepository.save(figura);
        var observacion = buildObservation(
            request.tipoMovimiento(),
            request.observacion(),
            stockActual,
            figura.getStockActual());
        var movimiento = pe.com.calixtore.entity.MovimientoInventarioEntity
            .builder()
            .figura(figura)
            .usuario(usuario)
            .tipoMovimiento(request.tipoMovimiento())
            .cantidad(cantidadMovimiento)
            .observacion(observacion)
            .fecha(LocalDateTime.now())
            .build();

        return MovimientoInventarioMapper.toResponse(
            repository.save(movimiento));
    }

    private void requirePositive(Integer cantidad) {
        if (cantidad == null || cantidad <= 0) {
            throw new BusinessRuleException(
                "INGRESO y SALIDA requieren una cantidad mayor que cero");
        }
    }

    private String buildObservation(
        TipoMovimiento tipo,
        String observacion,
        int stockAnterior,
        int stockNuevo) {
        if (tipo != TipoMovimiento.AJUSTE) {
            return observacion;
        }
        String base = "Ajuste de stock: " + stockAnterior + " -> " + stockNuevo;
        if (observacion == null || observacion.isBlank()) {
            return base;
        }
        return base + ". " + observacion;
    }
}
