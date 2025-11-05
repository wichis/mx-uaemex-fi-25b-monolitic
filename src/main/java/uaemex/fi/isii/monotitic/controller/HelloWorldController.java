package uaemex.fi.isii.monotitic.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import uaemex.fi.isii.monotitic.service.SaludoService;

@Controller
public class HelloWorldController {
    @Autowired
    private SaludoService saludoService;

    @GetMapping("public-page" )
    public String hello() {

        return "public-page";
    }

    @GetMapping("welcome")
    public String welcome(Model model) {


        // Logica del controlador (si es necesario)
        String mensajeDeSaludo = this.saludoService.obtenerSaludo("Ricardo");

        model.addAttribute("mensajeDeSaludoAttr", mensajeDeSaludo);

        return "welcome";
    }

    @GetMapping({"/welcome/{nombre}","/welcome/"})
    public String welcomeConNombre( @PathVariable( name="nombre", required = false) String nombre1, Model model) {
        String mensajeDeSaludo = this.saludoService.obtenerSaludo(nombre1);
        model.addAttribute("mensajeDeSaludoAttr", mensajeDeSaludo);
        return "welcome";
    }

}
