package pe.com.calixtore.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import pe.com.calixtore.service.DashboardService;

@Controller
public class InicioController {

    private final DashboardService dashboardService;

    public InicioController(DashboardService dashboardService) {
        this.dashboardService = dashboardService;
    }

    @GetMapping({"/", "/inicio", "/dashboard"})
    public String index(Model model) {
        model.addAttribute("dashboard", dashboardService.getDashboard());
        model.addAttribute("activePage", "inicio");
        return "index";
    }

    @GetMapping("/menuprincipal")
    public String menuPrincipal() {
        return "redirect:/";
    }
}
