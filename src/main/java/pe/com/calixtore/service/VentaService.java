package pe.com.calixtore.service;

import java.util.List;

import pe.com.calixtore.dto.VentaDto;

public interface VentaService {

    List<VentaDto.Response> findAll();

    VentaDto.Response findById(Integer id);

    VentaDto.Response registrar(VentaDto.Request request);

    VentaDto.Response disable(Integer id);
}
