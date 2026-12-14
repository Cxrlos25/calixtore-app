package pe.com.calixtore.service;

import java.util.List;

import pe.com.calixtore.dto.RolDto;

public interface RolService {

    List<RolDto.Response> findAll();

    RolDto.Response findById(Integer id);

    RolDto.Response create(RolDto.Request request);

    RolDto.Response update(Integer id, RolDto.Request request);

    RolDto.Response disable(Integer id);

    RolDto.Response enable(Integer id);
}
