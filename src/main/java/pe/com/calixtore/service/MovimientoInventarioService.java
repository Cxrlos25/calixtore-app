package pe.com.calixtore.service;

import java.util.List;

import pe.com.calixtore.dto.MovimientoInventarioDto;

public interface MovimientoInventarioService {

    List<MovimientoInventarioDto.Response> findAll();

    List<MovimientoInventarioDto.Response> findByFigura(Integer idFigura);

    MovimientoInventarioDto.Response findById(Integer id);

    MovimientoInventarioDto.Response registrar(
        MovimientoInventarioDto.Request request);
}
