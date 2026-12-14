package pe.com.calixtore.restcontroller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import jakarta.validation.Valid;
import pe.com.calixtore.dto.MovimientoInventarioDto;
import pe.com.calixtore.service.MovimientoInventarioService;

@RestController
@RequestMapping("/api/inventario/movimientos")
public class MovimientoInventarioRestController {

    private final MovimientoInventarioService service;

    public MovimientoInventarioRestController(
        MovimientoInventarioService service) {
        this.service = service;
    }

    @GetMapping
    public List<MovimientoInventarioDto.Response> findAll() {
        return service.findAll();
    }

    @GetMapping("/figura/{idFigura}")
    public List<MovimientoInventarioDto.Response> findByFigura(
        @PathVariable Integer idFigura) {
        return service.findByFigura(idFigura);
    }

    @PostMapping
    public ResponseEntity<MovimientoInventarioDto.Response> registrar(
        @Valid @RequestBody MovimientoInventarioDto.Request request) {
        return ResponseEntity.status(HttpStatus.CREATED)
            .body(service.registrar(request));
    }
}
