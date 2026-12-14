package pe.com.calixtore.controller;

import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import jakarta.validation.Valid;
import pe.com.calixtore.dto.ClienteDto;
import pe.com.calixtore.dto.form.ClienteForm;
import pe.com.calixtore.service.ClienteService;

@Controller
@RequestMapping("/clientes")
public class ClienteController {

    private final ClienteService service;

    public ClienteController(ClienteService service) {
        this.service = service;
    }

    @GetMapping({"", "/listar"})
    public String listar(Model model) {
        model.addAttribute("clientes", service.findAll());
        model.addAttribute("activePage", "clientes");
        return "clientes/listar";
    }

    @GetMapping("/habilitar")
    public String gestionarEstados(Model model) {
        model.addAttribute("clientes", service.findAllIncludingInactive());
        model.addAttribute("gestionEstado", true);
        model.addAttribute("activePage", "clientes");
        return "clientes/listar";
    }

    @GetMapping("/nuevo")
    @PreAuthorize("hasAnyRole('ADMIN','VENDEDOR')")
    public String nuevo(Model model) {
        model.addAttribute("form", new ClienteForm());
        model.addAttribute("activePage", "clientes");
        return "clientes/form";
    }

    @PostMapping
    @PreAuthorize("hasAnyRole('ADMIN','VENDEDOR')")
    public String crear(
        @Valid @ModelAttribute("form") ClienteForm form,
        BindingResult bindingResult,
        Model model) {
        if (bindingResult.hasErrors()) {
            model.addAttribute("activePage", "clientes");
            return "clientes/form";
        }
        service.create(toRequest(form));
        return "redirect:/clientes";
    }

    @GetMapping("/{id}")
    public String detalle(@PathVariable Integer id, Model model) {
        model.addAttribute("cliente", service.findById(id));
        model.addAttribute("activePage", "clientes");
        return "clientes/detalle";
    }

    @GetMapping("/{id}/editar")
    @PreAuthorize("hasAnyRole('ADMIN','VENDEDOR')")
    public String editar(@PathVariable Integer id, Model model) {
        model.addAttribute("form", toForm(service.findById(id)));
        model.addAttribute("idCliente", id);
        model.addAttribute("activePage", "clientes");
        return "clientes/form";
    }

    @PostMapping("/{id}")
    @PreAuthorize("hasAnyRole('ADMIN','VENDEDOR')")
    public String actualizar(
        @PathVariable Integer id,
        @Valid @ModelAttribute("form") ClienteForm form,
        BindingResult bindingResult,
        Model model) {
        if (bindingResult.hasErrors()) {
            model.addAttribute("idCliente", id);
            model.addAttribute("activePage", "clientes");
            return "clientes/form";
        }
        service.update(id, toRequest(form));
        return "redirect:/clientes/" + id;
    }

    @PostMapping("/{id}/estado")
    @PreAuthorize("hasAnyRole('ADMIN','VENDEDOR')")
    public String cambiarEstado(
        @PathVariable Integer id,
        @RequestParam boolean activo,
        @RequestParam(defaultValue = "false") boolean desdeHabilitar) {
        if (activo) {
            service.enable(id);
        } else {
            service.disable(id);
        }
        return desdeHabilitar
            ? "redirect:/clientes/habilitar"
            : "redirect:/clientes/" + id;
    }

    private ClienteDto.Request toRequest(ClienteForm form) {
        return new ClienteDto.Request(
            form.getNombres(),
            form.getApellidos(),
            form.getDocumentoIdentidad(),
            form.getDireccion(),
            form.getTelefono(),
            form.getCorreo(),
            form.getEstado());
    }

    private ClienteForm toForm(ClienteDto.Response response) {
        var form = new ClienteForm();
        form.setNombres(response.nombres());
        form.setApellidos(response.apellidos());
        form.setDocumentoIdentidad(response.documentoIdentidad());
        form.setDireccion(response.direccion());
        form.setTelefono(response.telefono());
        form.setCorreo(response.correo());
        form.setEstado(response.estado());
        return form;
    }
}
