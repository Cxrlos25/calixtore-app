package pe.com.calixtore.restcontroller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import jakarta.validation.Valid;
import pe.com.calixtore.dto.VentaDto;
import pe.com.calixtore.service.VentaService;

@RestController
@RequestMapping("/api/ventas")
public class VentaRestController {

    private final VentaService service;

    public VentaRestController(VentaService service) {
        this.service = service;
    }

    @GetMapping
    public List<VentaDto.Response> findAll() {
        return service.findAll();
    }

    @GetMapping("/{id}")
    public VentaDto.Response findById(@PathVariable Integer id) {
        return service.findById(id);
    }

    @PostMapping
    public ResponseEntity<VentaDto.Response> registrar(
        @Valid @RequestBody VentaDto.Request request) {
        return ResponseEntity.status(HttpStatus.CREATED)
            .body(service.registrar(request));
    }

    @PatchMapping("/{id}/disable")
    public VentaDto.Response disable(@PathVariable Integer id) {
        return service.disable(id);
    }
}
