package pe.com.calixtore.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import pe.com.calixtore.service.FiguraService;

@Controller
@RequestMapping("/catalogo")
public class CatalogoController {

    private final FiguraService figuraService;

    public CatalogoController(FiguraService figuraService) {
        this.figuraService = figuraService;
    }

    @GetMapping("/listar")
    public String listar(Model model) {
        return "redirect:/figuras";
    }
}
